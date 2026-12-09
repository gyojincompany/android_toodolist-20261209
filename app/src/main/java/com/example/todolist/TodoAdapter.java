package com.example.todolist;

import android.app.Activity;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.ArrayList;

public class TodoAdapter extends BaseAdapter {

    private Activity activity; //레이아웃 형태를 가져와서 화면 컨텍스트로 쓰기 위해 보관하는 참조
    private ArrayList<Todo> todoList; //할일 객체들의 목록

    //버튼 이벤트를 MainActivity에 전달하기 위한 인터페이스
    public interface TodoListener {
        void onEdit(Todo todo); //수정
        void onDelete(Todo todo); //삭제
        void onComplete(Todo todo, boolean completed); //완료 체크 변경
    }

    private TodoListener listener;

    public TodoAdapter(Activity activity, ArrayList<Todo> todoList, TodoListener listener) {
        this.activity = activity;
        this.todoList = todoList;
        this.listener = listener;
    }

    //전체 할일 항목의 개수
    @Override
    public int getCount() {
        return todoList.size();
    }

    //특정 할일 데이터 반환->특정 인덱스 위치의 할일 반환
    @Override
    public Object getItem(int position) {
        return todoList.get(position);
    }

    //특정 할일 데이터의 id가 반환
    @Override
    public long getItemId(int position) {
        return todoList.get(position).getId();
    }

    //각 행화면 구성 및 이벤트 연결->실제 화면에 표시될 행을 만들어주는 메서드
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = convertView;

        if(view == null) { // 사용할 view가 없으면 새 view 만들기
            LayoutInflater inflater = activity.getLayoutInflater();

            view = inflater.inflate(R.layout.item_todo,parent,false);
        }

        //현재 위치의 Todo 객체 가져오기
        Todo todo = todoList.get(position);

        //XML에 있는 view 연결하기
        CheckBox chkComplete = view.findViewById(R.id.chkComplete);

        TextView txtTodo = view.findViewById(R.id.txtTodo);

        Button btnEdit = view.findViewById(R.id.btnEdit);

        Button btnDelete = view.findViewById(R.id.btnDelete);

        //할일 내용 표시
        txtTodo.setText(todo.getTitle());

        //체크박스 상태 표시
        chkComplete.setOnCheckedChangeListener(null); //체크박스 리스너를 null로 비우기
        chkComplete.setChecked(todo.isCompleted()); //체크박스 상태에 따라 true, false 를 표시

        //완료된 할 일은 취소선 표시
        if (todo.isCompleted()) {
            txtTodo.setPaintFlags(
                    txtTodo.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );
        } else {
            txtTodo.setPaintFlags(
                    txtTodo.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );
        }

        //완료 상태 변경 -> 사용자가 체크박스를 누를 때 마다 변경 사실을 알림
        chkComplete.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {
                    if (listener != null) {
                        listener.onComplete(todo, isChecked);
                    }
                }
        );

        //수정 버튼
        btnEdit.setOnClickListener(v-> {
            if(listener !=null) {
                listener.onEdit(todo);
            }
        }
        );

        //삭제 버튼
        btnDelete.setOnClickListener(v-> {
            if(listener !=null) {
                listener.onDelete(todo);
            }
        }
        );

        return view;
    }
}
