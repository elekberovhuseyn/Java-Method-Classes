package com.huseynelekber.methodsandclasses;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    String username = "Huseyn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        System.out.println("onCreate called");
        testMethod();
        System.out.println(math(6, 4));
        System.out.println(StringMethod("salam  "));
        username = "Huseyn";
        System.out.println(username);

    makeMusicians();
    makeSimpsons();

    }

    public void makeMusicians(){
        Musicians huseyn = new Musicians ("Huseyn", "Piano", 20);
        Musicians elnur = new Musicians ("Elnur", "Gitara", 35);
        Musicians sakit = new Musicians ("Sakit", "Saksofon", 48);
        Musicians namiq = new Musicians ("Namiq", "Sintezator", 34);
        System.out.println("constructer called");
        System.out.println(huseyn.instrument + " " + huseyn.name + " " + huseyn.age);
        System.out.println(elnur.instrument+ " " + elnur.name + " " + elnur.age);
        System.out.println(sakit.instrument+ " " + sakit.name + " " + sakit.age);
        System.out.println(namiq.instrument+ " " + namiq.name + " " + namiq.age);}


    public void makeSimpsons(){

        Simpsons eli = new Simpsons ("Eli", "Engineer", 25);
        eli.age=26;
        System.out.println(eli.job + " " + eli.name + " " + eli.age);
    }


     public void testMethod() {
        int f = 4 + 4;
         System.out.println("value of f =" + f);


     }
    @Override
    protected void onResume() {
        super.onResume();

        System.out.println("onResume called");

        System.out.println(username);
    }


  public String StringMethod(String string){
        return string + "ayeee";
  }

   public int math(int a, int b){
        return a + b;
   }

    @Override
    protected void onStop() {
        super.onStop();
        System.out.println("onStop called");
        System.out.println(username);;

    }



    @Override
    protected void onPause() {
        super.onPause();

        System.out.println("onPause called");
        System.out.println(username);;
    }
}