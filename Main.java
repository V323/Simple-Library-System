import java.util.*;

public class Main {
        public static void main(String[] args) {

                ArrayList<LibraryItem> items = new ArrayList<>();

                items.add(new Book("0805354433", "Weiss, Mark Allen", "Data structures and algorithm analysis in C++"));
                items.add(new Book("0201308797", "Budd, Timothy",
                                "Data structures in C++ using the standard template library"));
                items.add(new Book("0534936245", "Swokowski, Earl William", "Calculus"));
                items.add(new Book("0789715392", "Gregory, Kate", "Using Visual C++ 6"));
                items.add(new Book("0789716356", "Bates, Jonathan", "Using visual C++ 6"));
                items.add(new Book("0321268492", "Shaffer, Clifford A.",
                                "A practical introduction to data structures and algorithm analysis"));
                items.add(new Book("0072943653", "Nyhoff, Larry R.",
                                "ADTs, data structures, and problem solving with C++"));
                items.add(new Book("0321197161", "Carrano, Frank M.",
                                "Data abstraction & problem solving with C++ : walls and mirrors"));
                items.add(new Book("0201700705", "Ford, William", "Data structures with C++ using STL"));
                items.add(new Book("0471241342", "Main, Michael", "Data structures and other objects using C++"));
                items.add(new Book("0534950973", "Cormen, Thomas H.", "Introduction to algorithms"));
                items.add(new Book("1568810116", "Cormen, Thomas H.", "Introduction to algorithms"));
                items.add(new Book("0262032937", "Cormen, Thomas H.", "Introduction to algorithms"));
                items.add(new Book("0131103628", "Kernighan, Brian W.", "The C programming language"));
                items.add(new Book("0131101633", "Kernighan, Brian W.", "The C programming language"));
                items.add(new Book("1571690956", "Waite, Mitchell", "C++ primer plus"));
                items.add(new Book("0672326973", "Prata, Stephen", "C++ primer plus"));
                items.add(new Book("0672318296", "Liberty, Jesse", "Teach yourself C++ in 21 days"));
                items.add(new Book("0672322226", "Liberty, Jesse", "Sams teach yourself C++ in 21 days"));
                items.add(new Book("0130852449", "Deitel, Harvey M.", "C++ : how to program"));
                items.add(new Book("0131827596", "Deitel, Harvey M.", "C++ how to program"));
                items.add(new Book("0764568523", "Davis, Stephen Randy", "C++ for dummies"));
                items.add(new Book("0672316501", "Lafore, Robert", "Object-oriented programming in C++"));
                items.add(new Book("0672323087", "Lafore, Robert", "Object-oriented programming in C++"));
                items.add(new Book("0201889544", "Stroustrup, Bjarne", "The C++ programming language"));
                items.add(new Book("020170073X", "Stroustrup, Bjarne", "The C++ programming language"));
                items.add(new Book("0596007612", "O'Reilly, Tim", "C++ in a nutshell"));
                items.add(new Book("0321200251", "Meyers, Scott",
                                "Effective C++ : 55 specific ways to improve your programs and designs"));
                items.add(new Book("020163371X", "Meyers, Scott",
                                "Effective C++ : 35 new ways to improve your programs and designs"));
                items.add(new Book("0201563649", "Lippman, Stanley B.", "C++ primer"));
                items.add(new Book("0201824701", "Lippman, Stanley B.", "C++ primer"));
                items.add(new Book("0201721481", "Lippman, Stanley B.", "C++ primer"));
                items.add(new Book("0764574922", "Mueller, John Paul", "C++ all-in-one desk reference for dummies"));
                items.add(new Book("0072227222", "Schildt, Herbert", "C++ : a beginner's guide"));
                items.add(new Book("0072232153", "Schildt, Herbert", "C++ : the complete reference"));
                items.add(new Book("0072226803", "Schildt, Herbert", "C : the complete reference"));
                items.add(new Book("020139829X", "Knuth, Donald Ervin", "The art of computer programming"));
                items.add(new Book("0201896834", "Knuth, Donald Ervin", "The art of computer programming"));
                items.add(new Book("0201896842", "Knuth, Donald Ervin", "The art of computer programming"));
                items.add(new Book("0201896850", "Knuth, Donald Ervin", "The art of computer programming"));
                items.add(new Book("0201558025", "Graham, Ronald L.",
                                "Concrete mathematics : a foundation for computer science"));
                items.add(new Book("0201485419", "Fowler, Martin",
                                "UML distilled : a brief guide to the standard object modeling language"));
                items.add(new Book("0321193687", "Fowler, Martin",
                                "UML distilled : a brief guide to the standard object modeling language"));
                items.add(new Book("0201895420", "Booch, Grady",
                                "Object-oriented analysis and design with applications"));
                items.add(new Book("020189551X", "Gamma, Erich",
                                "Design patterns : elements of reusable object-oriented software"));
                items.add(new Book("0596007124", "Freeman, Eric", "Head first design patterns"));
                items.add(new Book("0201633612", "Gamma, Erich",
                                "Design patterns : elements of reusable object-oriented software"));
                items.add(new Book("0596009208", "Sierra, Kathy", "Head first Java"));
                items.add(new Book("0131483986", "Deitel, Harvey M.", "Java : how to program"));
                items.add(new Book("0132222205", "Deitel, Harvey M.", "Java how to program"));
                items.add(new Book("0130341517", "Deitel, Harvey M.", "Java : how to program"));
                items.add(new Book("0072864028", "Lewis, John",
                                "Java software solutions : foundations of program design"));
                items.add(new Book("0131857258", "Horstmann, Cay S.", "Big Java"));
                items.add(new Book("0131487299", "Horstmann, Cay S.", "Core Java 2"));
                items.add(new Book("0130819336", "Eckel, Bruce", "Thinking in Java"));
                items.add(new Book("0201310090", "Bloch, Joshua", "Effective Java : programming language guide"));
                items.add(new Book("0321356683", "Bloch, Joshua", "Effective Java"));
                items.add(new Book("0072946520", "Liang, Y. Daniel", "Introduction to Java programming"));
                items.add(new Book("0596002858", "Flanagan, David", "Java in a nutshell"));
                items.add(new Book("0596000162", "Niemeyer, Patrick", "Learning Java"));
                items.add(new Book("0764574795", "Burd, Barry", "Java 2 for dummies"));
                items.add(new Book("007222469X", "Schildt, Herbert", "Java 2 : a beginner's guide"));
                items.add(new Book("0072230975", "Schildt, Herbert", "Java 2 : the complete reference"));
                items.add(new Book("0321349806", "Arnold, Ken", "The Java programming language"));
                items.add(new Book("0201704565", "Gosling, James", "The Java language specification"));
                items.add(new Book("0131016644", "Goodrich, Michael T.", "Data structures and algorithms in Java"));
                items.add(new Book("0201357938", "Weiss, Mark Allen",
                                "Data structures and problem solving using Java"));
                items.add(new Book("0131456180", "Carrano, Frank M.",
                                "Data abstraction and problem solving with Java : walls and mirrors"));
                items.add(new Book("0201725924", "Drozdek, Adam", "Data structures and algorithms in Java"));
                items.add(new Book("1592005875", "Lafore, Robert", "Data structures and algorithms in Java"));
                items.add(new Book("0596003382", "Lutz, Mark", "Learning Python"));
                items.add(new Book("0596000855", "Martelli, Alex", "Python in a nutshell"));
                items.add(new Book("0596007973", "Lutz, Mark", "Programming Python"));
                items.add(new Book("1565924649", "Lutz, Mark", "Learning Python"));
                items.add(new Book("0262011530", "Abelson, Harold",
                                "Structure and interpretation of computer programs"));
                items.add(new Book("020161622X", "Hunt, Andrew",
                                "The pragmatic programmer : from journeyman to master"));
                items.add(new Book("0201485672", "Fowler, Martin",
                                "Refactoring : improving the design of existing code"));
                items.add(
                                new Book("0132350882", "Martin, Robert C.",
                                                "Clean code : a handbook of agile software craftsmanship"));
                items.add(new Book("0134494164", "Martin, Robert C.",
                                "Clean architecture : a craftsman's guide to software structure and design"));
                items.add(new Book("0201709370", "McConnell, Steve", "Code complete"));
                items.add(new Book("0201710409", "Brooks, Frederick P.",
                                "The mythical man-month : essays on software engineering"));
                items.add(new Book("0131812785", "Sommerville, Ian", "Software engineering"));
                items.add(new Book("0072496681", "Pressman, Roger S.",
                                "Software engineering : a practitioner's approach"));
                items.add(new Book("047169469X", "Silberschatz, Abraham", "Operating system concepts"));
                items.add(new Book("0131439286", "Tanenbaum, Andrew S.", "Modern operating systems"));
                items.add(new Book("0131835238", "Tanenbaum, Andrew S.",
                                "Operating systems : design and implementation"));
                items.add(new Book("0131429388", "Stallings, William",
                                "Operating systems : internals and design principles"));
                items.add(new Book("013146454X", "Kurose, James F.",
                                "Computer networking : a top-down approach featuring the Internet"));
                items.add(new Book("032149770X", "Kurose, James F.", "Computer networking : a top-down approach"));
                items.add(new Book("0130661023", "Tanenbaum, Andrew S.", "Computer networks"));
                items.add(new Book("0131668366", "Forouzan, Behrouz A.", "Data communications and networking"));
                items.add(new Book("0131833111", "Stallings, William", "Data and computer communications"));
                items.add(new Book("013238082X", "Comer, Douglas E.",
                                "Computer networks and internets : with Internet applications"));
                items.add(new Book("0321210255", "Connolly, Thomas M.",
                                "Database systems : a practical approach to design, implementation, and management"));
                items.add(new Book("0072283637", "Silberschatz, Abraham", "Database system concepts"));
                items.add(new Book("0131007270", "Elmasri, Ramez", "Fundamentals of database systems"));
                items.add(new Book("0130112628", "Garcia-Molina, Hector", "Database systems : the complete book"));
                items.add(new Book("0072465638", "Ramakrishnan, Raghu", "Database management systems"));
                items.add(new Book("0262011863", "Russell, Stuart J.", "Artificial intelligence : a modern approach"));
                items.add(new Book("0070428077", "Mitchell, Tom M.", "Machine learning"));
                items.add(new Book("0387310738", "Bishop, Christopher M.", "Pattern recognition and machine learning"));
                items.add(new Book("0262194759", "Bishop, Christopher M.", "Neural networks for pattern recognition"));
                items.add(new Book("0262100419", "Haykin, Simon", "Neural networks : a comprehensive foundation"));
                items.add(new Book("013095069X", "Luger, George F.",
                                "Artificial intelligence : structures and strategies for complex problem solving"));
                items.add(new Book("0534947964", "Sipser, Michael", "Introduction to the theory of computation"));
                items.add(new Book("0201441241", "Hopcroft, John E.",
                                "Introduction to automata theory, languages, and computation"));
                items.add(new Book("0072473320", "Rosen, Kenneth H.", "Discrete mathematics and its applications"));
                items.add(new Book("0471476021", "Grimaldi, Ralph P.",
                                "Discrete and combinatorial mathematics : an applied introduction"));
                items.add(new Book("0471315230", "Anton, Howard", "Elementary linear algebra"));
                items.add(new Book("007242432X", "Strang, Gilbert", "Introduction to linear algebra"));
                items.add(new Book("0078824761", "Schildt, Herbert", "C++"));
                items.add(new Book("0534939724", "Louden, Kenneth C.", "Compiler construction"));
                items.add(new Book("1558603727", "Patterson, David A.", "Computer architecture"));
                items.add(new Book("0669279986", "Kershner, Helene G.", "Computer literacy"));
                items.add(new Book("155860491X", "Hennessy, John L.", "Computer organization and design"));

                GUI Ma7ataMydooobWeNazla=new GUI(items);
        }
}
