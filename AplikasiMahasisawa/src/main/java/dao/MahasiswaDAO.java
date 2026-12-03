package dao;

import config.HibernateUtil;
import model.ModelMahasiswa;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MahasiswaDAO {
    public void simpan(ModelMahasiswa mahasiswa) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(mahasiswa);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw new RuntimeException("Gagal menyimpan data mahasiswa", e);
        }
    }

    public List<ModelMahasiswa> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM ModelMahasiswa ORDER BY id", ModelMahasiswa.class
            ).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Gagal mengambil data mahasiswa", e);
        }
    }

    public void update(ModelMahasiswa mahasiswa) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(mahasiswa);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw new RuntimeException("Gagal mengubah data mahasiswa", e);
        }
    }

    public void hapus(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            ModelMahasiswa mahasiswa = session.get(ModelMahasiswa.class, id);
            if (mahasiswa != null) session.remove(mahasiswa);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw new RuntimeException("Gagal menghapus data mahasiswa", e);
        }
    }
}
