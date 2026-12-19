package com.yy.hiyo.tools.revenue.calculator.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private View a;
    private Context b;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    static class b extends RecyclerView.Adapter<a> {
        private List<String> i;
        private Context j;

        class a extends RecyclerView.a0 {
            private YYTextView b;
            final /* synthetic */ b c;

            public a(b r1, View r2) {
                this.c = r1;
                super(r2);
                this.b = (YYTextView) r2.findViewById(R.id.tv_instruction);
            }

            static /* synthetic */ YYTextView s(a r0) {
                return r0.b;
            }
        }

        public b(Context r1, List<String> r2) {
            this.i = r2;
            this.j = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
            r((a) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NonNull a r2, int r3) {
            a.s(r2).setText(this.i.get(r3));
        }

        @NonNull
        public a s(@NonNull ViewGroup r4, int r5) {
            return new a(this, LayoutInflater.from(this.j).inflate(R.layout.item_calculator_instruction_channel, r4, false));
        }
    }

    public d(@NonNull Context r2) {
        super(r2, R.style.normal_yydialog);
        this.b = r2;
        p();
    }

    private void p() {
        this.a = View.inflate(this.b, R.layout.dialog_calculator_instruction_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams((w0.j(this.b) * 5) / 6, -2);
        setContentView(this.a, r0);
        ArrayList r1 = new ArrayList();
        r1.add(x0.k(R.string.tips_calculator_instruction_dialog_1));
        r1.add(x0.k(R.string.tips_calculator_instruction_dialog_2));
        RecyclerView r2 = (RecyclerView) this.a.findViewById(R.id.rv_instruction);
        i r3 = new i(this.b, 1);
        r3.setDrawable(x0.e(R.drawable.shape_calculator_instruction_divider));
        r2.addItemDecoration(r3);
        r2.setLayoutManager(new LinearLayoutManager(this.b));
        r2.setAdapter(new b(this.b, r1));
        this.a.findViewById(R.id.btn_ok).setOnClickListener(new a(this));
    }
}
