<%-- 
    Document   : editeksperimen
    Created on : 11 Dec 2026, 21.26.56
    Author     : LENOVO
--%>

<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Eksperimen</title>
    </head>
    <body>
        <h2>Form Edit Eksperimen</h2>

        <%
            if ("1".equals(request.getParameter("err"))) {
                out.print("<p style='color:red;'>Akurasi tidak valid! Masukkan angka antara 0 sampai 100.</p>");
            }

            String id = "";
            String namaModel = "";
            String algoritma = "";
            double akurasi = 0;

            JDBC db = new JDBC();
            if (db.isConnected) {
                id = request.getParameter("id");
                ResultSet rs = db.getData("SELECT * FROM eksperimen WHERE id = '" + id + "'");
                if (rs != null && rs.next()) {
                    namaModel = rs.getString("nama_model");
                    algoritma = rs.getString("algoritma");
                    akurasi = rs.getDouble("akurasi");
                }
                db.disconnect();
            } else {
                out.print("<p>" + db.message + "</p>");
            }
        %>

        <form method="post" action="EksperimenServlet?m=upd&id=<%=id%>">
            Nama Model: <input type="text" name="nama_model" value="<%=namaModel%>" maxlength="50" required /><br /><br />
            Algoritma: <input type="text" name="algoritma" value="<%=algoritma%>" maxlength="30" required /><br /><br />
            Akurasi (%): <input type="number" step="any" min="0" max="100" name="akurasi" value="<%=akurasi%>" required /><br /><br />
            <input type="submit" value="Simpan Perubahan" />
        </form>
        <br />
        <a href="daftareksperimen.jsp">&larr; Kembali ke Daftar Eksperimen</a>
    </body>
</html>
