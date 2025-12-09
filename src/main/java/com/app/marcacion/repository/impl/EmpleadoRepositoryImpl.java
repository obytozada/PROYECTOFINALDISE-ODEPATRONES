package com.app.marcacion.repository.impl;

import com.app.marcacion.model.Empleado;
import com.app.marcacion.repository.IEmpleadoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class EmpleadoRepositoryImpl implements IEmpleadoRepository {

    private final EntityManager em;

    public EmpleadoRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Empleado guardar(Empleado e) {
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
        return e;
    }

    @Override
    public Empleado actualizar(Empleado e) {
        em.getTransaction().begin();
        Empleado actualizado = em.merge(e);
        em.getTransaction().commit();
        return actualizado;
    }

    @Override
    public void eliminar(Integer id) {
        em.getTransaction().begin();
        Empleado e = em.find(Empleado.class, id);
        if (e != null) {
            em.remove(e);
        }
        em.getTransaction().commit();
    }

    @Override
    public Empleado buscar(Integer id) {
        return em.find(Empleado.class, id);
    }

    @Override
    public List<Empleado> listar() {
        TypedQuery<Empleado> q = em.createQuery("SELECT e FROM Empleado e", Empleado.class);
        return q.getResultList();
    }

    @Override
    public Empleado buscarPorDocumento(String nroDocumento) {
        TypedQuery<Empleado> q = em.createQuery(
                "SELECT e FROM Empleado e WHERE e.nroDocumento = :nro", Empleado.class
        );
        q.setParameter("nro", nroDocumento);
        return q.getResultStream().findFirst().orElse(null);
    }

    @Override
    public boolean existeNroDocumento(String nroDocumento, int id) {
        String jpql = "SELECT COUNT(e) FROM Empleado e "
                + "WHERE e.nroDocumento = :nro "
                + "AND (:id = 0 OR e.id != :id)";

        Long count = em.createQuery(jpql, Long.class)
                .setParameter("nro", nroDocumento)
                .setParameter("id", id)
                .getSingleResult();

        return count != null && count > 0;
    }
}
