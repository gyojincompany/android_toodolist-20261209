package com.example.todolist;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    //화면 요소
    private EditText edtTodo;
    private Button btnAdd;
    private ListView listTodo;
    private TextView txtCount;

    //할일 목록
    private ArrayList<Todo> todoList;

    //어댑터
    private TodoAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //XML 화면 연결
        setContentView((R.layout.activity_main));

        //화면 요소 연결
        edtTodo = findViewById(R.id.edtTodo);
        btnAdd = findViewById(R.id.btnAdd);
        listTodo = findViewById(R.id.listTodo);
        txtCount = findViewById(R.id.txtCount);

        //ArrayList 생성
        todoList = new ArrayList<>();

        //Adapter 생성
        adapter = new TodoAdapter(
                this, todoList, new TodoAdapter.TodoListener() {
            @Override
            public void onEdit(Todo todo) {
                //수정 기능
            }

            @Override
            public void onDelete(Todo todo) {
                //삭제 기능
            }

            @Override
            public void onComplete(Todo todo, boolean completed) {
                //완료 체크 여부 변경
                todo.setCompleted(completed);

                //화면 갱신
                adapter.notifyDataSetChanged();

                //개수 갱신
                updateCount();

            }
        }
        );

        //listView와 Adapter 연결
        listTodo.setAdapter(adapter);

        //등록 버튼 클릭 이벤트
        btnAdd.setOnClickListener(v->{
            addTodo();
            }
        );

        //할 일 개수 표시
        updateCount();
    }

    //할 일 등록 메서드
    private void addTodo() {
        String title = edtTodo.getText() //사용자가 입력한 텍스트 가져오기
                .toString().trim();
        //공백으로 입력되었는지 여부 검사
        if(title.isEmpty()) { //텍스트를 입력하지 않고 등록버튼 클릭시 토스트 메시지 출력
            Toast.makeText(this, "할 일은 반드시 입력하세요.", Toast.LENGTH_SHORT)
                    .show();
            return;
        }

        //새로운 Todo객체 생성
        Todo todo = new Todo(
                todoList.size()+1 ,title, false
        );

        //기존 할일 리스트에 새 할일이 추가
        todoList.add(todo);

        //Adapter 화면 갱신
        adapter.notifyDataSetChanged();

        //입력창 비우기
        edtTodo.setText("");

        //할일 개수 갱신
        updateCount();

        Toast.makeText(this,"할 일이 등록되었습니다.", Toast.LENGTH_SHORT).show();

    }

    //할 일 개수 표시 메소드
    private void updateCount() {
        int total = todoList.size(); //기존의 할일 전체 갯수

        int completedCount = 0; //완료된 할일의 갯수

        //완료된 할일의 갯수->completed
        for(Todo todo:todoList) {
            if(todo.isCompleted()){
                completedCount++;
            }
        }

        txtCount.setText("전체" + total + "개 / 완료 " + completedCount + "개");
    }

}