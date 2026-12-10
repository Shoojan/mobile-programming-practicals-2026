package com.example.mobileprogrammingpracticals2026.advanced.sqlite;

import android.content.Context;
import android.view.ContentInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.mobileprogrammingpracticals2026.R;

import java.util.List;

public class SubjectAdapter extends BaseAdapter {

    private final Context context;
    private final List<Subject> subjectList;

    public SubjectAdapter(Context context, List<Subject> subjectList){
        this.context = context;
        this.subjectList = subjectList;
    }

    @Override
    public int getCount() {
        return subjectList.size();
    }

    @Override
    public Object getItem(int position) {
        return subjectList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView == null){
            convertView = LayoutInflater.from(context).inflate(
                    R.layout.subject_item,
                    parent,
                    false
            );
        }

        View subjectColorView = convertView.findViewById(R.id.subjectItemColorView);
        TextView subjectNameView = convertView.findViewById(R.id.subjectItemName);

        Subject subject = subjectList.get(position);
        subjectColorView.setBackgroundColor(subject.getColor());
        subjectNameView.setText(subject.getName());

        return convertView;
    }
}
