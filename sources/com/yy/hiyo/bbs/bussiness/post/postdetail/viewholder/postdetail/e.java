package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import com.yy.hiyo.bbs.base.z;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class e extends BaseItemBinder.ViewHolder<CommentReplyReplyPostInfo> {
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView f;
    private boolean g;
    private g h;
    private BasePostInfo i;

    class a implements View.OnClickListener {
        final /* synthetic */ CommentReplyReplyPostInfo a;
        final /* synthetic */ e b;

        a(e r1, CommentReplyReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (e.t(this.b) == null) goto L9;
            m0 r6 = new m0();
            if (e.u(this.b) == null) goto L7;
            r6.j(e.u(this.b).getToken());
            r6.g(this.a.getCommentId());
            r6.i(this.a.getPostId());
            r6.h(e.u(this.b).getPostId());
        L7:
            r6.f(1);
            e.t(this.b).c(this.a.getPostId(), true ^ this.a.getLiked(), r6);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ CommentReplyReplyPostInfo a;
        final /* synthetic */ e b;

        b(e r1, CommentReplyReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (e.t(this.b) == null) goto L6;
            e.t(this.b).e(this.a);
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ CommentReplyReplyPostInfo a;
        final /* synthetic */ e b;

        c(e r1, CommentReplyReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (e.t(this.b) == null) goto L6;
            e.t(this.b).b(this.a);
            return;
        }
    }

    class d extends ClickableSpan {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ e b;

        d(e r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r3) {
            if (e.t(this.b) == null) goto L6;
            e.t(this.b).a(this.a.replyUid);
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
            r2.setColor(com.yy.base.utils.i.e("#0091ff"));
            r2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e$e, reason: collision with other inner class name */
    class C1106e extends ClickableSpan {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ e b;

        C1106e(e r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r3) {
            if (e.t(this.b) == null) goto L6;
            e.t(this.b).a(this.a.getCreatorUid().longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
            r2.setColor(com.yy.base.utils.i.e("#0b0505"));
            r2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    class f extends ClickableSpan {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ e c;

        f(e r1, CommentReplyPostInfo r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View r4) {
            ArrayList<Long> r5 = this.a.getTextSection().getMMentionedUidList();
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.size() > this.b) goto L7;
            return;
        L7:
            if (e.t(this.c) == null) goto L12;
            e.t(this.c).a(r5.get(this.b).longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    public interface g {
        void a(long r1);

        void b(BasePostInfo r1);

        void c(String r1, boolean r2, m0 r3);

        void d(BasePostInfo r1);

        void e(BasePostInfo r1);
    }

    public e(View r2, BasePostInfo r3, boolean r4) {
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.tv_reply_like);
        this.c = (TextView) r2.findViewById(R.id.tv_reply_reply_content);
        this.d = (TextView) r2.findViewById(R.id.tv_reply_time);
        this.f = (TextView) r2.findViewById(R.id.tv_reply_reply);
        this.g = r4;
        this.i = r3;
    }

    public static /* synthetic */ boolean s(e r0, CommentReplyReplyPostInfo r1, View r2) {
        return r0.w(r1, r2);
    }

    static /* synthetic */ g t(e r0) {
        return r0.h;
    }

    static /* synthetic */ BasePostInfo u(e r0) {
        return r0.i;
    }

    private void v(CommentReplyPostInfo r19, TextView r20) {
        String r3 = x.b(r19.getCreatorNick(), 15);
        String r5 = "@" + x.b(r19.replyNick, 15);
        String r7 = r3 + " " + r5 + " " + EmojiManager.INSTANCE.getExpressionString(r19.getTextSection().getMTxt());
        int r9 = (r3 + " " + r5 + " ").length();
        if (this.i != null) goto L5;
    L11:
        SpannableStringBuilder r10 = new SpannableStringBuilder(r7);
        r10.setSpan(new StyleSpan(1), 0, r3.length(), 33);
        d r12 = new d(this, r19);
        r10.setSpan(new C1106e(this, r19), 0, r3.length(), 33);
        r10.setSpan(r12, r7.indexOf(r5), r7.indexOf(r5) + r5.length(), 33);
        if (this.i != null) goto L14;
    L20:
        ArrayList<Integer> r4 = r19.getTextSection().getMMentionedIndexList();
        if (r4 == null) goto L35;
        Iterator<Integer> r6 = r4.iterator();
    L24:
        if (r6.hasNext() == false) goto L35;
        int r8 = r6.next().intValue();
        int r11 = r4.indexOf(Integer.valueOf(r8));
        if (r11 == (-1)) goto L24;
        f r13 = new f(this, r19, r11);
        if (r19.getTextSection().getMMentionedList() == null) goto L24;
        if (r19.getTextSection().getMMentionedList().size() <= r11) goto L24;
        String r14 = r19.getTextSection().getMMentionedList().get(r11);
        int r15 = r8 + r9;
        if ((("@" + r14).length() + r15) > r7.length()) goto L24;
        r10.setSpan(r13, r15, ("@" + r14).length() + r15, 18);
        r10.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r15, ("@" + r14).length() + r15, 33);
    L35:
        r20.setText(r10);
        r20.setMovementMethod(com.yy.framework.core.ui.p.b());
        return;
    L14:
        if (r19.getCreatorUid() == null) goto L20;
        if (this.i.getCreatorUid() == null) goto L20;
        if (r19.getCreatorUid().longValue() != this.i.getCreatorUid().longValue()) goto L20;
        r10.setSpan(new com.yy.hiyo.bbs.widget.n(com.yy.base.utils.i.e("#FFF9EB"), com.yy.base.utils.i.e("#FFB802")), (x.b(r19.getCreatorNick(), 15) + " ").length(), (x.b(r19.getCreatorNick(), 15) + " ").length() + x0.k(R.string.short_tips_detail_author).length(), 33);
        goto L20
    L5:
        if (r19.getCreatorUid() == null) goto L11;
        if (this.i.getCreatorUid() == null) goto L11;
        if (r19.getCreatorUid().longValue() != this.i.getCreatorUid().longValue()) goto L11;
        r7 = r3 + " " + x0.k(R.string.short_tips_detail_author) + r5 + " " + r19.getTextSection().getMTxt();
        r9 = (r3 + " " + x0.k(R.string.short_tips_detail_author) + r5 + " ").length();
        goto L11
    }

    private /* synthetic */ boolean w(CommentReplyReplyPostInfo r1, View r2) {
        g r3 = this.h;
        if (r3 == null) goto L6;
        r3.d(r1);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentReplyReplyPostInfo r1) {
        x(r1);
    }

    public void x(final CommentReplyReplyPostInfo r4) {
        super.setData(r4);
        z.a(r4.getLiked(), this.b);
        v(r4, this.c);
        TextView r0 = this.d;
        com.yy.hiyo.bbs.base.f r1 = com.yy.hiyo.bbs.base.f.a;
        r0.setText(r1.b(r4.getModifyTime()));
        String r2 = r1.a(r4.getLikeCnt());
        TextView r3 = this.b;
        if ("0".equals(r2) == false) goto L5;
        r2 = "";
    L5:
        r3.setText(r2);
        this.b.setOnClickListener(new a(this, r4));
        this.itemView.setOnClickListener(new b(this, r4));
        this.itemView.setOnLongClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.d(this, r4));
        this.f.setOnClickListener(new c(this, r4));
        com.yy.base.logger.m.l("CommentReplyReplyViewHolder", "item: " + r4.getCommentId() + ", showHightLight: " + r4.showHightLight + ", showGray: " + r4.showGray, new Object[0]);
        if (r4.showHightLight == false) goto L10;
    L7:
        View r5 = this.itemView;
        int r6 = com.yy.base.utils.i.e("#fff9e8");
    L8:
        r5.setBackgroundColor(r6);
        return;
    L10:
        if (r4.showGray == true) goto L7;
        r5 = this.itemView;
        r6 = com.yy.base.utils.i.e("#ffffff");
        goto L8
    }

    public void y(g r1) {
        this.h = r1;
    }
}
