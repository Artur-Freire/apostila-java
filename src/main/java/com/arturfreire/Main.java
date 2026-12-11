package com.arturfreire;

import com.arturfreire.dao.AlunoDAO;
import com.arturfreire.dao.AlunoDAOImpl;
import com.arturfreire.model.Aluno;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
   static void main(String[] args) {
       Aluno a1 = new Aluno(1, "Artur", "A", 9.0);
       Aluno a2 = new Aluno(1, "Artur", "A", 9.0);   // outro objeto, mesmo id

       Set<Aluno> alunos = new HashSet<>();
       alunos.add(a1);
       alunos.add(a2);

       System.out.println(alunos.size());
       System.out.println(a1.equals(a2));
   }
}
