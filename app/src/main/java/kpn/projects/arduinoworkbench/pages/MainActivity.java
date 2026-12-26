package kpn.projects.arduinoworkbench.pages;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

import kpn.projects.arduinoworkbench.R;
import kpn.projects.arduinoworkbench.models.Component;
import kpn.projects.arduinoworkbench.models.ComponentType;

public class MainActivity extends AppCompatActivity {
    List<ComponentType> types;
    List<Component> components;
    BottomNavigationView bottomNav;
    FrameLayout fragmentHolder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNav = findViewById(R.id.bottomNav);
        setUpNavBar();
        fragmentHolder = findViewById(R.id.fragmentHolder);
    }

    private void setUpNavBar(){
        bottomNav.setOnItemSelectedListener(item ->{
            int id = item.getItemId();
            if(id == R.id.nav_settings){
                //TODO: switch to settings fragment
                return true;
            }
            else if(id == R.id.nav_component_list){
                //TODO: switch to components fragment
                return true;
            }
            else if(id == R.id.nav_project_list){
                //TODO: switch to projects fragment
                return true;
            }
            else if(id == R.id.nav_shopping_list){
                //TODO: switch to shopping fragment
                return true;
            }

            return false;
        });
    }
}