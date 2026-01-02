package tp4.univ.paris13;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import tp4.univ.paris13.jpa.JPAUtil;
import tp4.univ.paris13.model.Personne;

import java.util.List;

public class TestJPA {
    public static void main(String[] args) {
        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = JPAUtil.getEntityManager();
            tx = em.getTransaction();
            tx.begin();

            // === 1. JPQL (type-safe) ===
            TypedQuery<Personne> jpqlQuery = em.createQuery("FROM Personne", Personne.class);
            List<Personne> personnesJPQL = jpqlQuery.getResultList();
            System.out.println("WITH JPQL QUERY : " + personnesJPQL.size());

            // === 2. Criteria API (type-safe) ===
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Personne> cq = cb.createQuery(Personne.class);
            Root<Personne> root = cq.from(Personne.class);
            cq.select(root);
            List<Personne> personnesCriteria = em.createQuery(cq).getResultList();
            System.out.println("With Criteria API : " + personnesCriteria.size());

            // === 3. Native SQL – TYPE-SAFE VIA CAST ===
            @SuppressWarnings("unchecked")
            TypedQuery<Personne> sqlQuery = (TypedQuery<Personne>) em.createNativeQuery(
                "SELECT * FROM PERSONNE",
                Personne.class
            );
            List<Personne> personnesSQL = sqlQuery.getResultList();
            System.out.println("WITH SQL QUERY : " + personnesSQL.size());

            // === Requête custom : Personnes à Paris ===
            String ville = "Paris";

            // Criteria + JOIN
            CriteriaQuery<Personne> cqVille = cb.createQuery(Personne.class);
            Root<Personne> rootVille = cqVille.from(Personne.class);
            Join<Personne, tp4.univ.paris13.model.Adresse> joinAddr = rootVille.join("adresse", JoinType.INNER);
            cqVille.select(rootVille).where(cb.equal(joinAddr.get("ville"), ville));
            List<Personne> personnesParVilleCrit = em.createQuery(cqVille).getResultList();

            // JPQL + JOIN
            List<Personne> personnesParVilleJPQL = em.createQuery(
                "FROM Personne p JOIN p.adresse a WHERE a.ville = :ville", Personne.class)
                .setParameter("ville", ville)
                .getResultList();

            // Native SQL + TYPE-SAFE VIA CAST
            @SuppressWarnings("unchecked")
            TypedQuery<Personne> sqlVilleQuery = (TypedQuery<Personne>) em.createNativeQuery(
                "SELECT p.* FROM PERSONNE p JOIN ADRESSE a ON p.ID_ADRESSE = a.ID WHERE a.VILLE = :ville",
                Personne.class
            );
            sqlVilleQuery.setParameter("ville", ville);
            List<Personne> personnesParVilleSQL = sqlVilleQuery.getResultList();

            System.out.println("Personnes à " + ville + " (Criteria) : " + personnesParVilleCrit.size());
            System.out.println("Personnes à " + ville + " (JPQL) : " + personnesParVilleJPQL.size());
            System.out.println("Personnes à " + ville + " (SQL) : " + personnesParVilleSQL.size());

            tx.commit();
            System.out.println("Done");

        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
            JPAUtil.close();
        }
    }
}