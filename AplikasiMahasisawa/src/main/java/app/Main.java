package app;

import javax.swing.SwingUtilities;
import controller.MahasiswaController;
import config.HibernateUtil;
import view.MahasiswaView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                MahasiswaView view = new MahasiswaView();
                new MahasiswaController(view);
                view.tampilkan();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Runtime.getRuntime().addShutdownHook(new Thread(HibernateUtil::shutdown));
    }
}
