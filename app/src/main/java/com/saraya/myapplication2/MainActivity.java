package com.saraya.myapplication2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    //متغير مشان نبدل بين الصورتين يلي حطيناهم
    private boolean isFirstImage = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //هان ربطت المتغيرات بالعناصر يلي عنا
        EditText etName = findViewById(R.id.etName);
        EditText etAge = findViewById(R.id.etAge);
        ImageView ivAvatar = findViewById(R.id.ivAvatar);
        Button btnChange = findViewById(R.id.btnChangeImage);
        Button btnShow = findViewById(R.id.btnShowGreeting);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        //زر عرض الترحيب
        btnShow.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String age = etAge.getText().toString().trim();
            // ال if بتتحقق اذا في حقول فاضية او لا
            if (name.isEmpty() || age.isEmpty()) {
                tvGreeting.setText("Please fill all fields");
                tvGreeting.setAlpha(1f);
            //اذا ما في حقول فضية بعرض النص الترحيبي
            } else {
                tvGreeting.setText("Hello " + name + ", you are " + age + " years old. Welcome to Mobile Apps!");
                // جزئية البونص هاي ضفت انيميشن يكبر يوم يظهر انو يكون صغير ويكبر لحد ما تظهر كاملة
                tvGreeting.setScaleX(0f);
                tvGreeting.setScaleY(0f);
                tvGreeting.animate().scaleX(1f).scaleY(1f).setDuration(1500);
            }
        });
        //الزر المسؤول عن تغير الصورة
        btnChange.setOnClickListener(v -> {
            if (isFirstImage) {
                ivAvatar.setImageResource(R.drawable.avatar2);
                isFirstImage = false;
            } else {
                ivAvatar.setImageResource(R.drawable.avatar1);
                isFirstImage = true;
            }
        });
        //الزر يلي بعمل reset بمسح كل البيانات وبرجع الصورة الديفولت الها
        btnReset.setOnClickListener(v -> {
            etName.setText(""); // هان بمسحلنا الاسم
            etAge.setText("");  //وهان بسمح العمر
            tvGreeting.setText("Your greeting will appear here"); //وهان برجع النص الافتراضي يلي كنا حاطينو يظظهر اول اشي
            tvGreeting.setAlpha(1f);
            ivAvatar.setImageResource(R.drawable.avatar1);// برجع الصورة الافتراضية الاولى
            isFirstImage = true;
        });
    }
}