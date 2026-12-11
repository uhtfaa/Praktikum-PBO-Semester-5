/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author LENOVO
 */
@WebServlet(name = "EksperimenServlet", urlPatterns = {"/EksperimenServlet"})
public class EksperimenServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String menu = request.getParameter("m");
        String id = request.getParameter("id");
        String namaModel = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        String akurasiStr = request.getParameter("akurasi");

        // Validasi angka akurasi (harus antara 0 sampai 100)
        double akurasi = -1;
        boolean valid = false;
        try {
            if (akurasiStr != null && !akurasiStr.trim().isEmpty()) {
                akurasi = Double.parseDouble(akurasiStr);
                if (akurasi >= 0 && akurasi <= 100) {
                    valid = true;
                }
            }
        } catch (NumberFormatException e) {
            valid = false;
        }

        // Jika tidak valid, kembalikan ke form masing-masing tanpa menyimpan
        if (!valid) {
            if ("upd".equals(menu)) {
                response.sendRedirect("editeksperimen.jsp?id=" + id + "&err=1");
            } else {
                response.sendRedirect("tambaheksperimen.jsp?err=1");
            }
            return;
        }

        // Jika valid, jalankan INSERT atau UPDATE ke database
        JDBC db = new JDBC();
        if (db.isConnected) {
            if ("upd".equals(menu)) {
                String sql = "UPDATE eksperimen SET "
                        + "nama_model = '" + namaModel + "', "
                        + "algoritma = '" + algoritma + "', "
                        + "akurasi = " + akurasi + " "
                        + "WHERE id = '" + id + "'";
                db.runQuery(sql);
            } else {
                String sql = "INSERT INTO eksperimen (nama_model, algoritma, akurasi) VALUES ("
                        + "'" + namaModel + "', "
                        + "'" + algoritma + "', "
                        + akurasi + ")";
                db.runQuery(sql);
            }
            db.disconnect();
        }

        response.sendRedirect("daftareksperimen.jsp");
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
