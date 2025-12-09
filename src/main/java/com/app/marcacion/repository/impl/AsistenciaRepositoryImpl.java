package com.app.marcacion.repository.impl;

import com.app.marcacion.model.Asistencia;
import com.app.marcacion.repository.IAsistenciaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AsistenciaRepositoryImpl implements IAsistenciaRepository {

    private final EntityManager em;

    public AsistenciaRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Asistencia guardar(Asistencia a) {
        em.getTransaction().begin();
        em.persist(a);
        em.getTransaction().commit();
        return a;
    }

    @Override
    public Asistencia actualizar(Asistencia a) {
        em.getTransaction().begin();
        Asistencia actualizado = em.merge(a);
        em.getTransaction().commit();
        return actualizado;
    }

    @Override
    public Optional<Asistencia> buscarPorEmpleadoYFecha(Integer idEmpleado, LocalDate fecha) {
        TypedQuery<Asistencia> q = em.createQuery(
                "SELECT a FROM Asistencia a WHERE a.empleado.id = :idEmpleado AND a.fecha = :fecha",
                Asistencia.class
        );
        q.setParameter("idEmpleado", idEmpleado);
        q.setParameter("fecha", fecha);
        List<Asistencia> result = q.getResultList();
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @Override
    public List<Asistencia> listar() {
        TypedQuery<Asistencia> q = em.createQuery("SELECT a FROM Asistencia a", Asistencia.class);
        return q.getResultList();
    }

    @Override
    public List<Asistencia> buscarPorEmpleadoYMes(Integer anio, Integer mes, String nroDocumento) {
        TypedQuery<Asistencia> q = em.createQuery(
                "SELECT a FROM Asistencia a "
                + "WHERE a.empleado.nroDocumento = :nroDocumento "
                + "AND FUNCTION('YEAR', a.fecha) = :anio "
                + "AND FUNCTION('MONTH', a.fecha) = :mes "
                + "ORDER BY a.fecha ASC", Asistencia.class
        );
        q.setParameter("nroDocumento", nroDocumento);
        q.setParameter("anio", anio);
        q.setParameter("mes", mes);

        return q.getResultList();
    }
}
