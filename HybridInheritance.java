class Grandfather{
    void Property(){
        System.out.println("Take Property");
    }
}
class Father extends Grandfather{
    void Paisa(){
        System.out.println("Give always Money");
    }
}
class Son extends Father{
    void Study(){
        System.out.println(" Always Learning");
    }
}
class Uncle extends Grandfather{
    void HalfProperty(){
        System.out.println("GrandFather ki half Property");
    }
}
class Daughter extends Uncle{
    void Kharche(){
        System.out.println("Paise udana");
    }
}
class BSon extends Uncle{
    void UBeta(){
        System.out.println("Uncle Ka bada beta");
    }
}
public class HybridInheritance {
    public static void main(String[] args) {
        Grandfather g=new Grandfather();
        g.Property();
        System.out.println("---------------------");
        Father f=new Father();
        f.Property();f.Paisa();
        System.out.println("---------------------");
        Son  s=new Son();
        s.Property();s.Paisa();s.Study();
        System.out.println("---------------------");
        Uncle u=new Uncle();
        u.HalfProperty();u.Property();
        System.out.println("---------------------");
        Daughter d=new Daughter();
        d.HalfProperty();d.Kharche();d.Property();
        System.out.println("---------------------");
        BSon b=new BSon();
        b.HalfProperty();b.Property();b.UBeta();
    }
}
