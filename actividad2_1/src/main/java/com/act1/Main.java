package com.act1;

import java.util.Date;
import java.util.List;

import com.act1.daos.CategoriaDao;
import com.act1.daos.NoticiaDao;
import com.act1.daos.PermisoDao;
import com.act1.daos.RolDao;
import com.act1.daos.UsuarioDao;
import com.act1.entitys.Categorias;
import com.act1.entitys.Noticias;
import com.act1.entitys.Permisos;
import com.act1.entitys.Roles;
import com.act1.entitys.Usuario;
import com.act1.utils.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        HibernateUtil.getSessionFactory();
        // CREAMOS PERMISOS Y LO GUARDAMOS
        PermisoDao permisoDao = new PermisoDao();
        Permisos permiso = new Permisos("tipo");
        permisoDao.guardarPermiso(permiso);

        // CREAMOS USUARIO Y LO GUARDAMOS
        UsuarioDao usuarioDao = new UsuarioDao();
        Usuario usuario = new Usuario("Pepe", "Perico", "78451278S", new Date(1998 - 02 - 03), true);
        usuarioDao.guardarUsuario(usuario, permiso.getIdPermiso());
        List<Usuario> usuarios = usuarioDao.getUsuarios();
        usuarios.forEach(s -> System.out.println(s.getNombre()));

        // CREAMOS ROLES Y LO GUARDAMOS
        RolDao rolDao = new RolDao();
        Roles rol = new Roles("Organizador");
        rolDao.guardarRol(rol);

        // CREAMOS CATEGORIAS Y LAS GUARDAMOS
        CategoriaDao categoriaDao = new CategoriaDao();
        Categorias categoria = new Categorias("Primera");
        categoriaDao.guardarCategoria(categoria);

        // CREAMOS NOTICIAS Y LAS GUARDAMOS
        NoticiaDao noticiaDao = new NoticiaDao();
        Noticias noticia = new Noticias("Titulo", "Texto", (byte) 127);
        noticiaDao.guardarNoticia(noticia);

    }
}