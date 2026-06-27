package ModeloLogin;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
public class ServicioCorreo {
    // REEMPLAZA ESTO CON TUS DATOS REALES
    private final String correoRemitente = "sislab.asistencia.uai@gmail.com"; 
    private final String passwordRemitente = "blcquaaxirslboca";  

    public boolean enviarCodigo(String correoDestino, String codigoGenerado) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.setProperty("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.port", "587");
        props.setProperty("mail.smtp.user", correoRemitente);
        props.setProperty("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // Evita errores de seguridad modernos

        Session session = Session.getDefaultInstance(props);

        try {
            MimeMessage mensaje = new MimeMessage(session);
            // El "Sistema SISLAB" es el nombre que verá el usuario en su bandeja de entrada
            mensaje.setFrom(new InternetAddress(correoRemitente, "Sistema SISLAB"));
            mensaje.addRecipient(Message.RecipientType.TO, new InternetAddress(correoDestino));
            mensaje.setSubject("Código de Recuperación - SISLAB");
            
            // Diseñamos el cuerpo del correo con un poco de HTML básico
            String contenido = "<h2>Recuperación de Contraseña</h2>"
                    + "<p>Has solicitado restablecer tu contraseña en el sistema de asistencia.</p>"
                    + "<p>Tu código de seguridad de 6 dígitos es: <b>" + codigoGenerado + "</b></p>"
                    + "<p><i>Si no solicitaste este cambio, por favor ignora este correo.</i></p>";
            
            mensaje.setContent(contenido, "text/html; charset=utf-8");

            Transport t = session.getTransport("smtp");
            t.connect(correoRemitente, passwordRemitente);
            t.sendMessage(mensaje, mensaje.getAllRecipients());
            t.close();
            
            return true; // Se envió correctamente
        } catch (Exception e) {
            System.out.println("Error al enviar el correo: " + e.getMessage());
            return false; // Falló el envío
        }
    }
}
