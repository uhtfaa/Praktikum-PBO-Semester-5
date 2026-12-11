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
@ WebServlet (name = "BarangServlet", urlPatterns = {"/BarangServlet"})
public class BarangServlet extends HttpServlet {

        protected void processRequest(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
            response.setContentType("text/html;charset=UTF-8");

            JDBC db = new JDBC();
            if (db.isConnected) {
                // Membaca parameter 'm' dari URL untuk menentukan jenis aksi CRUD
                String menu = request.getParameter("m");

                if ("upd".equals(menu)) {
                    String id = request.getParameter("id");
                    String nama = request.getParameter("nama");
                    db.runQuery("update barang set nama = '" + nama + "' where id_barang = '" + id + "'");
                } else if ("del".equals(menu)) {
                    String id = request.getParameter("id");
                    db.runQuery("delete from barang where id_barang = '" + id + "'");
                } else {
                    String nama = request.getParameter("nama");
                    db.runQuery("insert into barang (nama) values ('" + nama + "')");
                }
                db.disconnect();
            }

            // Mengarahkan browser berpindah ke halaman daftarbarang.jsp setelah insert selesai
            response.sendRedirect("daftarbarang.jsp");
        }

        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
            processRequest(request, response);
        }

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
            processRequest(request, response);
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
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }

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
