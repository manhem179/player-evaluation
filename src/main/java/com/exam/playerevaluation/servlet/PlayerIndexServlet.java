package com.exam.playerevaluation.servlet;

import com.exam.playerevaluation.dao.IndexerDAO;
import com.exam.playerevaluation.dao.PlayerDAO;
import com.exam.playerevaluation.dao.PlayerIndexDAO;
import com.exam.playerevaluation.model.Indexer;
import com.exam.playerevaluation.model.Player;
import com.exam.playerevaluation.model.PlayerIndex;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "PlayerIndexServlet", urlPatterns = {"/player-index"})
public class PlayerIndexServlet extends HttpServlet {
    
    private PlayerIndexDAO playerIndexDAO;
    private PlayerDAO playerDAO;
    private IndexerDAO indexerDAO;
    
    @Override
    public void init() throws ServletException {
        playerIndexDAO = new PlayerIndexDAO();
        playerDAO = new PlayerDAO();
        indexerDAO = new IndexerDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null || action.isEmpty()) {
            // Load all player indices
            List<PlayerIndex> playerIndices = playerIndexDAO.getAllPlayerIndices();
            List<Indexer> indexers = indexerDAO.getAllIndexers();
            
            request.setAttribute("playerIndices", playerIndices);
            request.setAttribute("indexers", indexers);
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } else if ("edit".equals(action)) {
            // Load player index for editing
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    Integer id = Integer.parseInt(idStr);
                    PlayerIndex playerIndex = playerIndexDAO.getPlayerIndexById(id);
                    List<Indexer> indexers = indexerDAO.getAllIndexers();
                    
                    if (playerIndex != null) {
                        request.setAttribute("playerIndex", playerIndex);
                        request.setAttribute("indexers", indexers);
                        request.getRequestDispatcher("/edit.jsp").forward(request, response);
                    } else {
                        response.sendRedirect(request.getContextPath() + "/player-index?error=notfound");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect(request.getContextPath() + "/player-index?error=invalid");
                }
            }
        } else if ("delete".equals(action)) {
            // Delete player index
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    Integer id = Integer.parseInt(idStr);
                    boolean success = playerIndexDAO.deletePlayerIndex(id);
                    if (success) {
                        response.sendRedirect(request.getContextPath() + "/player-index?success=deleted");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/player-index?error=deletefailed");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect(request.getContextPath() + "/player-index?error=invalid");
                }
            }
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            handleAdd(request, response);
        } else if ("update".equals(action)) {
            handleUpdate(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/player-index?error=invalidaction");
        }
    }
    
    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String playerName = request.getParameter("playerName");
        String playerAge = request.getParameter("playerAge");
        String indexIdStr = request.getParameter("indexId");
        String valueStr = request.getParameter("value");
        
        // Validation
        String error = validateInput(playerName, playerAge, indexIdStr, valueStr);
        if (error != null) {
            response.sendRedirect(request.getContextPath() + "/player-index?error=" + error);
            return;
        }
        
        try {
            Integer indexId = Integer.parseInt(indexIdStr);
            Float value = Float.parseFloat(valueStr);
            
            // Validate value range
            Indexer indexer = indexerDAO.getIndexerById(indexId);
            if (indexer == null) {
                response.sendRedirect(request.getContextPath() + "/player-index?error=indexnotfound");
                return;
            }
            
            if (value < indexer.getValueMin() || value > indexer.getValueMax()) {
                response.sendRedirect(request.getContextPath() + "/player-index?error=valueoutofrange");
                return;
            }
            
            // Find or create player
            Player player = playerDAO.findPlayerByNameAndAge(playerName, playerAge);
            if (player == null) {
                player = new Player();
                player.setName(playerName);
                player.setFullName(playerName);
                player.setAge(playerAge);
                player.setIndexId(indexId);
                Integer playerId = playerDAO.insertPlayer(player);
                if (playerId == null) {
                    response.sendRedirect(request.getContextPath() + "/player-index?error=createplayerfailed");
                    return;
                }
                player.setPlayerId(playerId);
            }
            
            // Create PlayerIndex
            PlayerIndex playerIndex = new PlayerIndex();
            playerIndex.setPlayerId(player.getPlayerId());
            playerIndex.setIndexId(indexId);
            playerIndex.setValue(value);
            
            Integer id = playerIndexDAO.insertPlayerIndex(playerIndex);
            if (id != null) {
                response.sendRedirect(request.getContextPath() + "/player-index?success=added");
            } else {
                response.sendRedirect(request.getContextPath() + "/player-index?error=addfailed");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/player-index?error=invalidnumber");
        }
    }
    
    private void handleUpdate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String playerName = request.getParameter("playerName");
        String playerAge = request.getParameter("playerAge");
        String indexIdStr = request.getParameter("indexId");
        String valueStr = request.getParameter("value");
        
        // Validation
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/player-index?error=missingid");
            return;
        }
        
        String error = validateInput(playerName, playerAge, indexIdStr, valueStr);
        if (error != null) {
            response.sendRedirect(request.getContextPath() + "/player-index?error=" + error);
            return;
        }
        
        try {
            Integer id = Integer.parseInt(idStr);
            Integer indexId = Integer.parseInt(indexIdStr);
            Float value = Float.parseFloat(valueStr);
            
            // Validate value range
            Indexer indexer = indexerDAO.getIndexerById(indexId);
            if (indexer == null) {
                response.sendRedirect(request.getContextPath() + "/player-index?error=indexnotfound");
                return;
            }
            
            if (value < indexer.getValueMin() || value > indexer.getValueMax()) {
                response.sendRedirect(request.getContextPath() + "/player-index?error=valueoutofrange");
                return;
            }
            
            // Find or create player
            Player player = playerDAO.findPlayerByNameAndAge(playerName, playerAge);
            if (player == null) {
                player = new Player();
                player.setName(playerName);
                player.setFullName(playerName);
                player.setAge(playerAge);
                player.setIndexId(indexId);
                Integer playerId = playerDAO.insertPlayer(player);
                if (playerId == null) {
                    response.sendRedirect(request.getContextPath() + "/player-index?error=createplayerfailed");
                    return;
                }
                player.setPlayerId(playerId);
            }
            
            // Update PlayerIndex
            PlayerIndex playerIndex = new PlayerIndex();
            playerIndex.setId(id);
            playerIndex.setPlayerId(player.getPlayerId());
            playerIndex.setIndexId(indexId);
            playerIndex.setValue(value);
            
            boolean success = playerIndexDAO.updatePlayerIndex(playerIndex);
            if (success) {
                response.sendRedirect(request.getContextPath() + "/player-index?success=updated");
            } else {
                response.sendRedirect(request.getContextPath() + "/player-index?error=updatefailed");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/player-index?error=invalidnumber");
        }
    }
    
    private String validateInput(String playerName, String playerAge, String indexIdStr, String valueStr) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return "playernamerequired";
        }
        if (playerName.length() > 64) {
            return "playernametoolong";
        }
        if (playerAge == null || playerAge.trim().isEmpty()) {
            return "playeragerequired";
        }
        if (playerAge.length() > 10) {
            return "playeragetoolong";
        }
        if (indexIdStr == null || indexIdStr.trim().isEmpty()) {
            return "indexrequired";
        }
        if (valueStr == null || valueStr.trim().isEmpty()) {
            return "valuerequired";
        }
        try {
            Float.parseFloat(valueStr);
        } catch (NumberFormatException e) {
            return "invalidvalue";
        }
        return null;
    }
}
