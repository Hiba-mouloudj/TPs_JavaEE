package tp4.univ.paris13;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import tp4.univ.paris13.hibernate.HibernateUtil;
import tp4.univ.paris13.model.Personne;

import java.util.List;

import static org.hibernate.cfg.AvailableSettings.JAKARTA_JDBC_URL; // Pas utilisé ici

public class Test {
    public static void main(String[] args) {
        try (SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            Transaction tx = session.beginTransaction();

            // 1. Criteria API
            List<Personne> personnesCriteria = session.createQuery("from Personne", Personne.class).list();
            System.out.println("With Criteria API (via createQuery) : " + personnesCriteria.size());

            // 2. HQL
            Query<Personne> hqlQuery = session.createQuery("FROM Personne", Personne.class);
            List<Personne> personnesHQL = hqlQuery.list();
            System.out.println("WITH HQL QUERY : " + personnesHQL.size());

            // 3. SQL Natif
            List<Object[]> personnesSQL = session.createNativeQuery("SELECT * FROM PERSONNE", Object[].class).list();
            System.out.println("WITH SQL QUERY : " + personnesSQL.size());

            // Requête custom : Personnes par ville (ex: Paris)
            String ville = "Paris";
            // Criteria (Hibernate 6+ utilise JPA Criteria)
            var cb = session.getCriteriaBuilder();
            var criteria = cb.createQuery(Personne.class);
            var root = criteria.from(Personne.class);
            criteria.select(root).where(cb.equal(root.get("adresse").get("ville"), ville));
            List<Personne> personnesParVille = session.createQuery(criteria).list();

            // HQL
            List<Personne> hqlVille = session.createQuery("FROM Personne p WHERE p.adresse.ville = :ville", Personne.class)
                    .setParameter("ville", ville).list();

            // SQL Natif (avec mapping)
            List<Personne> sqlVille = session.createNativeQuery(
                    "SELECT p.* FROM PERSONNE p JOIN ADRESSE a ON p.ID_ADRESSE = a.ID WHERE a.VILLE = :ville", Personne.class)
                    .setParameter("ville", ville).list();

            System.out.println("Personnes à " + ville + " (Criteria) : " + personnesParVille.size());
            System.out.println("Personnes à " + ville + " (HQL) : " + hqlVille.size());
            System.out.println("Personnes à " + ville + " (SQL) : " + sqlVille.size());

            tx.commit();
            System.out.println("Done");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}