package com.yy.hiyo.ktvtool.list.searchsong;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import java.util.List;
import net.ihago.ktv.api.search.SuggestedRecord;
import net.ihago.ktv.api.search.SuggestedRecordType;

/* JADX INFO: loaded from: classes8.dex */
public class b extends RecyclerView.Adapter<C1994b> {
    private Context i;
    private List<com.yy.hiyo.ktvtool.base.bean.a> j;
    private c k;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.ktvtool.base.bean.a b;
        final /* synthetic */ b c;

        a(b r1, int r2, com.yy.hiyo.ktvtool.base.bean.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.r(this.c) == null) goto L6;
            b.r(this.c).E9(this.a, this.b);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.searchsong.b$b, reason: collision with other inner class name */
    static class C1994b extends RecyclerView.a0 {
        private YYTextView b;
        private YYImageView c;
        private YYTextView d;

        public C1994b(View r2) {
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_ktv_associate_search);
            this.c = (YYImageView) r2.findViewById(R.id.iv_head);
            this.d = (YYTextView) r2.findViewById(R.id.tv_bottom);
        }

        static /* synthetic */ YYTextView s(C1994b r0) {
            return r0.d;
        }

        static /* synthetic */ YYImageView t(C1994b r0) {
            return r0.c;
        }

        static /* synthetic */ YYTextView u(C1994b r0) {
            return r0.b;
        }
    }

    interface c {
        void E9(int r1, com.yy.hiyo.ktvtool.base.bean.a r2);
    }

    public b(Context r1) {
        this.i = r1;
    }

    static /* synthetic */ c r(b r0) {
        return r0.k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.yy.hiyo.ktvtool.base.bean.a> r0 = this.j;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((C1994b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull C1994b r7, int r8) {
        if (r8 != (this.j.size() - 1)) goto L5;
        YYTextView r0 = C1994b.s(r7);
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        com.yy.hiyo.ktvtool.base.bean.a r2 = this.j.get(r8);
        SuggestedRecord r3 = r2.b();
        if (r3 == null) goto L26;
        SuggestedRecordType r4 = r3.type;
        int r5 = R.drawable.icon_ktv_associate_search_sing;
        if (r4 != null) goto L11;
    L15:
        YYImageView r6 = C1994b.t(r7);
    L16:
        r6.setImageResource(r5);
    L17:
        String r9 = r3.value;
        String r10 = r2.a();
        if (TextUtils.isEmpty(r9) == false) goto L20;
        C1994b.u(r7).setText("");
        goto L26
    L20:
        if (TextUtils.isEmpty(r10) == true) goto L24;
        int r11 = r9.indexOf(r10);
        if (r11 == (-1)) goto L24;
        ForegroundColorSpan r12 = new ForegroundColorSpan(x0.b(R.color.modify_roominfo_tag_selected));
        SpannableStringBuilder r13 = new SpannableStringBuilder(r9);
        r13.setSpan(r12, r11, r10.length() + r11, 33);
        C1994b.u(r7).setText(r13);
    L24:
        C1994b.u(r7).setText(r9);
        goto L26
    L11:
        if (r4 != SuggestedRecordType.kSuggestedIsSinger) goto L14;
        r6 = C1994b.t(r7);
        r5 = R.drawable.icon_ktv_associate_search_singer;
        goto L16
    L14:
        if (r4 != SuggestedRecordType.kSuggestedIsSong) goto L17;
    L26:
        r7.itemView.setOnClickListener(new a(this, r8, r2));
        return;
    L5:
        r0 = C1994b.s(r7);
        r1 = 8;
        goto L6
    }

    @NonNull
    public C1994b t(@NonNull ViewGroup r3, int r4) {
        return new C1994b(LayoutInflater.from(this.i).inflate(R.layout.layout_ktv_search_associate_result_channel, r3, false));
    }

    public void u(c r1) {
        this.k = r1;
    }
}
