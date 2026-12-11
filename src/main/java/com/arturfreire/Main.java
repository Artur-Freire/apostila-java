package com.arturfreire;

import com.arturfreire.dao.AlunoDAO;
import com.arturfreire.dao.AlunoDAOImpl;
import com.arturfreire.model.Aluno;

import java.sql.SQLException;
import java.util.*;

public class Main {
   static void main(String[] args) {
       Map<Integer, Aluno> buscar = new HashMap<>();
       buscar.put(3, new Aluno(3, "Artur", "A", 9.0));
       Aluno aluno = buscar.get(3);
       System.out.println("Aluno: " + aluno);
   }
}
