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
       Set<String> Aluno = new HashSet<>();
       Aluno.add("Artur");
       Aluno.add("Marcelo");
       Aluno.add("Artur");

       Set<String> nomes = new HashSet<>();
       System.out.println(nomes.add("Artur"));     // true  (entrou)
       System.out.println(nomes.add("Marcelo"));   // true  (entrou)
       System.out.println(nomes.add("Artur"));     // false (já existia, foi ignorado)

       System.out.println("Tamanho: " + nomes.size());   // 2
       System.out.println(nomes);
   }
}
