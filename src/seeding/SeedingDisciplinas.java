/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package seeding;

import Connection.ConnectionFactory;
import classes.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.dao.AlunoDAO;
import model.dao.DisciplinaDAO;

/**
 *
 * @author pedro
 */
public class SeedingDisciplinas implements SeedingControl {

    @Override
    public boolean tableIsEmpty() {
        Connection con = ConnectionFactory.getDatabaseConnection(); //abrindo conexao
        PreparedStatement stmt = null;  //preparando a sql para execucao
        ResultSet rs = null;
        boolean tabelaVazia = true;
        try {
            stmt = con.prepareStatement("SELECT * FROM disciplinas");
            rs = stmt.executeQuery();           
            while(rs.next()){
                tabelaVazia = false;
                break;
            }           
        } catch (SQLException ex) {
            Logger.getLogger(DisciplinaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            ConnectionFactory.closeConnection(con, stmt, rs);
        }
        return tabelaVazia;

    }

    @Override
    public void seeding() {
        if (this.tableIsEmpty()){
            Connection con = null;
            Statement stmt = null;
            try {
                con = ConnectionFactory.getInitialConnection();
                stmt = con.createStatement();         
                stmt.close();
                ConnectionFactory.closeConnection(con);
                con = ConnectionFactory.getDatabaseConnection();
                stmt = con.createStatement();
                String useDatabaseSQL = "USE avaliaunb;";
                stmt.executeUpdate(useDatabaseSQL);
                //populando o banco de dados de disciplinas
                String seedingDisc= """
                                     INSERT INTO disciplinas (nome, codigo, departamento, horas, listaProfessores)
                                            VALUES ("Circuitos Elétricos Avançados", "ELE0203", "Departamento de Engenharia Elétrica", 60, "Walter White"),
                                            ("Eletrônica Digital Aplicada", "ELE0345", "Departamento de Engenharia Elétrica", 60, "Walter White,Hermione Granger"),
                                            ("Sistemas de Energia Renovável", "ELE0110", "Departamento de Engenharia Elétrica", 60, "Hermione Granger"),
                                            ("Cálculo Numérico Computacional", "MAT0451", "Departamento de Matemática", 60, "Sheldon Cooper"),
                                            ("Álgebra Linear Aplicada", "MAT0308", "Departamento de Matemática", 60, "Sheldon Cooper"),
                                            ("Mecânica Clássica", "FIS0205", "Departamento de Física", 60, "Tony Stark,Ellen Ripley"),
                                            ("Física Experimental Avançada", "FIS0370", "Departamento de Física", 60, "Tony Stark"),
                                            ("Astrofísica Teórica", "FIS0102", "Departamento de Física", 60, "Ellen Ripley"),
                                            ("Introdução à Programação", "CIC0101", "Departamento de Ciência da Computação", 60, "Neo Anderson"),
                                            ("Estruturas de Dados", "CIC0202", "Departamento de Ciência da Computação", 60, "Neo Anderson"),
                                            ("Inteligência Artificial", "CIC0303", "Departamento de Ciência da Computação", 60, "Ada Lovelace"),
                                            ("Segurança da Informação", "CIC0404", "Departamento de Ciência da Computação", 60, "Ada Lovelace"),
                                            ("Redes de Computadores", "CIC0505", "Departamento de Ciência da Computação", 60, "Elliot Alderson,Neo Anderson,Ada Lovelace"),
                                            ("Sistemas Operacionais", "CIC0606", "Departamento de Ciência da Computação", 60, "Elliot Alderson"),
                                            ("Genética Molecular", "BIO0101", "Departamento de Biologia", 60, "Charles Xavier"),
                                            ("Ecologia e Sustentabilidade", "BIO0202", "Departamento de Biologia", 60, "Charles Xavier"),
                                            ("Microbiologia Avançada", "BIO0303", "Departamento de Biologia", 60, "Dana Scully"),
                                            ("Imunologia", "BIO0404", "Departamento de Biologia", 60, "Dana Scully"),
                                            ("Bioquímica", "BIO0505", "Departamento de Biologia", 60, "Bruce Banner"),
                                            ("Biotecnologia", "BIO0606", "Departamento de Biologia", 60, "Bruce Banner"),
                                            ("Química Geral", "QUI0101", "Departamento de Química", 60, "Walter White"),
                                            ("Química Orgânica", "QUI0202", "Departamento de Química", 60, "Walter White"),
                                            ("Química Inorgânica", "QUI0303", "Departamento de Química", 60, "Jesse Pinkman"),
                                            ("Química Analítica", "QUI0404", "Departamento de Química", 60, "Jesse Pinkman"),
                                            ("Radioquímica", "QUI0505", "Departamento de Química", 60, "Marie Curie"),
                                            ("Química dos Materiais", "QUI0606", "Departamento de Química", 60, "Marie Curie"),
                                            ("Introdução à Filosofia", "FIL0101", "Departamento de Filosofia", 60, "Sócrates"),
                                            ("Ética e Moral", "FIL0202", "Departamento de Filosofia", 60, "Sócrates"),
                                            ("Filosofia Política", "FIL0303", "Departamento de Filosofia", 60, "Tyrion Lannister"),
                                            ("Filosofia da Ciência", "FIL0404", "Departamento de Filosofia", 60, "Tyrion Lannister"),
                                            ("Metafísica", "FIL0505", "Departamento de Filosofia", 60, "Morpheus"),
                                            ("Filosofia da Mente", "FIL0606", "Departamento de Filosofia", 60, "Morpheus,Tyrion Lannister"),
                                            ("História Antiga", "HIS0101", "Departamento de História", 60, "Indiana Jones"),
                                            ("História Medieval", "HIS0202", "Departamento de História", 60, "Indiana Jones"),
                                            ("História Moderna", "HIS0303", "Departamento de História", 60, "Daenerys Targaryen"),
                                            ("História Contemporânea", "HIS0404", "Departamento de História", 60, "Daenerys Targaryen"),
                                            ("Arqueologia", "HIS0505", "Departamento de História", 60, "Lara Croft,Daenerys Targaryen"),
                                            ("História da Arte", "HIS0606", "Departamento de História", 60, "Lara Croft"),
                                            ("Teoria Literária", "LET0202", "Departamento de Letras", 60, "William Shakespeare"),
                                            ("Literatura Nórdica", "LET0303", "Departamento de Letras", 60, "Lisbeth Salander"),
                                            ("Escrita Criativa", "LET0404", "Departamento de Letras", 60, "Lisbeth Salander,William Shakespeare"),
                                            ("Literatura Americana", "LET0505", "Departamento de Letras", 60, "Atticus Finch"),
                                            ("Literatura e Sociedade", "LET0606", "Departamento de Letras", 60, "Atticus Finch"),
                                            ("Literatura Francesa", "LET0707", "Departamento de Letras", 60, "Edmond Dantès"),
                                            ("Literatura Gótica", "LET0909", "Departamento de Letras", 60, "Conde Drácula"),
                                            ("Mitologia e Folclore", "LET1010", "Departamento de Letras", 60, "Conde Drácula"),
                                            ("Literatura Inglesa do Século XIX", "LET1111", "Departamento de Letras", 60, "Elizabeth Bennet"),
                                            ("Crítica Literária", "LET1212", "Departamento de Letras", 60, "Elizabeth Bennet"),
                                            ("Literatura Policial", "LET1313", "Departamento de Letras", 60, "Sherlock Holmes"),
                                            ("Narrativa e Investigação", "LET1414", "Departamento de Letras", 60, "Sherlock Holmes, Conde Drácula"),
                                            ("Psicologia do Desenvolvimento", "PSI0101", "Departamento de Psicologia", 60, "Raven Roth"),
                                            ("Psicologia das Emoções", "PSI0202", "Departamento de Psicologia", 60, "Raven Roth"),
                                            ("Psicologia Social", "PSI0303", "Departamento de Psicologia", 60, "Carly Shay"),
                                            ("Psicologia da Comunicação", "PSI0404", "Departamento de Psicologia", 60, "Carly Shay"),
                                            ("Psicologia da Aventura", "PSI0505", "Departamento de Psicologia", 60, "Finn Mertens"),
                                            ("Psicologia e Imaginação", "PSI0606", "Departamento de Psicologia", 60, "Finn Mertens"),
                                            ("Arte e Super-Heróis", "ART0101", "Departamento de Artes", 60, "Robin"),
                                            ("Desenho e Ilustração", "ART0202", "Departamento de Artes", 60, "Robin"),
                                            ("Arte Performática", "ART0404", "Departamento de Artes", 60, "Starfire"),
                                            ("Esportes Tecnológicos", "EDF0101", "Departamento de Educação Física", 60, "Cyborg"),
                                            ("Treinamento Funcional", "EDF0202", "Departamento de Educação Física", 60, "Cyborg"),
                                            ("Artes Marciais", "EDF0303", "Departamento de Educação Física", 60, "Sam Puckett,Cyborg"),
                                            ("Yoga e Meditação", "EDF0606", "Departamento de Educação Física", 60, "Marceline"),
                                            ("Composição Musical", "MUS0101", "Departamento de Música", 60, "Freddie Benson"),
                                            ("Produção Musical", "MUS0202", "Departamento de Música", 60, "Freddie Benson, Mutano"),
                                            ("Música e Transformação", "MUS0505", "Departamento de Música", 60, "Mutano"),
                                            ("Improvisação Musical", "MUS0606", "Departamento de Música", 60, "Mutano");
                                             """;
                stmt.executeUpdate(seedingDisc);
                
            }
            catch(SQLException ex){
                Logger.getLogger(AlunoDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Erro ao atualizar!" + ex);
            }finally{
                if (stmt != null) {
                    try {
                        stmt.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(AlunoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                ConnectionFactory.closeConnection(con);
            }      
        }
    }

}
