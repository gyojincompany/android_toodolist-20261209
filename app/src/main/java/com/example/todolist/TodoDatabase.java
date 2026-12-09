package com.example.todolist;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class TodoDatabase extends SQLiteOpenHelper {

    //데이터베이스 정보
    private static final String DB_NAME = "todolist.db";

    private static final int DB_VERSION = 1; //테이블이 변경되면 숫자가 변경

    //테이블 이름
    private static final String TABLE_NAME = "todolist";

    public TodoDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    //데이터베이스 table 최초 생성
    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_NAME + "(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "completed INTEGER DEFAULT 0)";
        db.execSQL(sql); //sql문 실행
    }

    //데이터베이스 변경 시
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String sql = "DROP TABLE IF EXISTS " + TABLE_NAME;
        db.execSQL(sql);
        onCreate(db);
    }

    //할일 등록 메서드
    public void insertTodo(String title) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("title", title);
        values.put("completed", 0);

        db.insert(TABLE_NAME, null, values);

        db.close();
    }

    //할일 전체 조회
    public ArrayList<Todo> getAllTodolist() {
        ArrayList<Todo> todlist = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME +
                        " ORDER BY id DESC", null
        );
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
            boolean completed = cursor.getInt(
                    cursor.getColumnIndexOrThrow("completed")) == 1;
            //1이면 true 저장, 0이면 false가 저장

            Todo todo = new Todo(id, title, completed);
            todlist.add(todo);
        }
        cursor.close();
        db.close();
        return todlist;
    }

    //할일 수정
    public void updateTodo(Todo todo) { //인수 todo-> 수정할 todo
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("title", todo.getTitle());
        values.put("completed", todo.isCompleted() ? 1:0);
        //completed 값이 true면 1이 저장, false면 0이 저장
        db.update(
                TABLE_NAME,
                values,
                "id = ?",
                new String[]{
                        String.valueOf(todo.getId())
                }
        );
        db.close();
    }

    //할일 삭제
    public void deleteTodo(int id) { //인수->삭제할 todo의 id
        SQLiteDatabase db = getWritableDatabase();

        db.delete(
                TABLE_NAME,
                "id = ?",
                new String[]{
                        String.valueOf(todo.getId())
                }
        );
        db.close();
    }
}
