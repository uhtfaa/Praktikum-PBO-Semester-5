<%-- 
    Document   : daftareksperimen
    Created on : 11 Dec 2026, 21.26.35
    Author     : LENOVO
--%>

<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Eksperimen Model</title>
    </head>
    <body>
        <h2>Daftar Eksperimen Model</h2>

        <%
            int totalEksperimen = 0;
            double rataAkurasi = 0.0;
            double maxAkurasi = 0.0;

            JDBC db = new JDBC();
            if (db.isConnected) {
                // 1. Mengambil ringkasan statistik menggunakan query SQL
                ResultSet rsStat = db.getData(
                        "SELECT COUNT(*) AS total, AVG(akurasi) AS rata, MAX(akurasi) AS tertinggi FROM eksperimen"
                );
                if (rsStat != null && rsStat.next()) {
                    totalEksperimen = rsStat.getInt("total");
                    rataAkurasi = rsStat.getDouble("rata");
                    maxAkurasi = rsStat.getDouble("tertinggi");
                }
        %>

        <!-- Ringkasan Statistik -->
        <div>
            <p><strong>Jumlah Total Eksperimen:</strong> <%= totalEksperimen%></p>
            <p><strong>Rata-rata Akurasi:</strong> <%= String.format("%.2f", rataAkurasi)%>%</p>
            <p><strong>Akurasi Tertinggi:</strong> <%= String.format("%.2f", maxAkurasi)%>%</p>
        </div>

        <p><a href="tambaheksperimen.jsp">+ Tambah Eksperimen</a></p>

        <!-- Tabel Daftar Eksperimen -->
        <table border="1" cellpadding="6" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <%
                    // 2. Mengambil seluruh data eksperimen
                    ResultSet rs = db.getData("SELECT * FROM eksperimen");
                    while (rs != null && rs.next()) {
                        int id = rs.getInt("id");
                        String namaModel = rs.getString("nama_model");
                        String algoritma = rs.getString("algoritma");
                        double akurasi = rs.getDouble("akurasi");
                        String status = (akurasi >= 80) ? "Baik" : "Perlu Ditingkatkan";

                        out.print("<tr>");
                        out.print("<td>" + id + "</td>");
                        out.print("<td>" + namaModel + "</td>");
                        out.print("<td>" + algoritma + "</td>");
                        out.print("<td>" + akurasi + "%</td>");
                        out.print("<td>" + status + "</td>");
                        out.print("<td><a href='editeksperimen.jsp?id=" + id + "'>Update</a></td>");
                        out.print("</tr>");
                    }
                    db.disconnect();
                } else {
                    out.print("<p>" + db.message + "</p>");
                }
            %>
        </table>
    </body>
</html>
