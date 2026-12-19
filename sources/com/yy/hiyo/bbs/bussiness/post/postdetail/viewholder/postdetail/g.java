package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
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
import com.yy.hiyo.bbs.base.z;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class g extends BaseItemBinder.ViewHolder<CommentReplyPostInfo> {
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView f;
    private BasePostInfo g;
    private boolean h;
    private f i;

    class a extends ClickableSpan {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ g b;

        a(g r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r3) {
            if (g.t(this.b) == null) goto L6;
            g.t(this.b).a(this.a.getCreatorUid().longValue());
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

    class b extends ClickableSpan {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ g c;

        b(g r1, CommentReplyPostInfo r2, int r3) {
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
            if (g.t(this.c) == null) goto L12;
            g.t(this.c).a(r5.get(this.b).longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ g b;

        c(g r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (g.t(this.b) == null) goto L9;
            m0 r6 = new m0();
            if (g.u(this.b) == null) goto L7;
            r6.j(g.u(this.b).getToken());
            r6.g(this.a.getCommentId());
            r6.i(this.a.getPostId());
            r6.h(g.u(this.b).getPostId());
        L7:
            r6.f(1);
            g.t(this.b).c(this.a.getPostId(), true ^ this.a.getLiked(), r6);
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ g b;

        d(g r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (g.t(this.b) == null) goto L6;
            g.t(this.b).e(this.a);
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ CommentReplyPostInfo a;
        final /* synthetic */ g b;

        e(g r1, CommentReplyPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (g.t(this.b) == null) goto L6;
            g.t(this.b).b(this.a);
            return;
        }
    }

    public interface f {
        void a(long r1);

        void b(BasePostInfo r1);

        void c(String r1, boolean r2, m0 r3);

        void d(BasePostInfo r1);

        void e(BasePostInfo r1);
    }

    public g(@NonNull View r2, BasePostInfo r3, boolean r4) {
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.tv_reply_like);
        this.c = (TextView) r2.findViewById(R.id.tv_reply_content);
        this.d = (TextView) r2.findViewById(R.id.tv_reply_time);
        this.f = (TextView) r2.findViewById(R.id.tv_reply_reply);
        this.g = r3;
        this.h = r4;
    }

    public static /* synthetic */ boolean s(g r0, CommentReplyPostInfo r1, View r2) {
        return r0.v(r1, r2);
    }

    static /* synthetic */ f t(g r0) {
        return r0.i;
    }

    static /* synthetic */ BasePostInfo u(g r0) {
        return r0.g;
    }

    private /* synthetic */ boolean v(CommentReplyPostInfo r1, View r2) {
        f r3 = this.i;
        if (r3 == null) goto L6;
        r3.d(r1);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentReplyPostInfo r1) {
        w(r1);
    }

    public void w(final CommentReplyPostInfo r15) {
        super.setData(r15);
        z.a(r15.getLiked(), this.b);
        String r0 = x.b(r15.getCreatorNick(), 15);
        int r2 = (r0 + " ").length();
        StringBuilder r4 = new StringBuilder();
        r4.append(r0);
        r4.append(" ");
        EmojiManager r5 = EmojiManager.INSTANCE;
        r4.append(r5.getExpressionString(r15.getTextSection().getMTxt()));
        String r6 = r4.toString();
        if (this.g != null) goto L5;
    L11:
        a r7 = new a(this, r15);
        SpannableStringBuilder r8 = new SpannableStringBuilder();
        r8.append(r6);
        r8.setSpan(r7, 0, r0.length(), 33);
        if (this.g != null) goto L14;
    L20:
        ArrayList<Integer> r1 = r15.getTextSection().getMMentionedIndexList();
        if (r1 == null) goto L35;
        Iterator<Integer> r3 = r1.iterator();
    L24:
        if (r3.hasNext() == false) goto L35;
        int r9 = r3.next().intValue();
        int r10 = r1.indexOf(Integer.valueOf(r9));
        if (r10 == (-1)) goto L24;
        b r11 = new b(this, r15, r10);
        if (r15.getTextSection().getMMentionedList() == null) goto L24;
        if (r15.getTextSection().getMMentionedList().size() <= r10) goto L24;
        String r12 = r15.getTextSection().getMMentionedList().get(r10);
        int r13 = r9 + r2;
        if ((("@" + r12).length() + r13) > r6.length()) goto L24;
        r8.setSpan(r11, r13, ("@" + r12).length() + r13, 33);
        r8.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r13, ("@" + r12).length() + r13, 33);
    L35:
        this.c.setText(r8);
        this.c.setMovementMethod(com.yy.framework.core.ui.p.b());
        this.c.setClickable(false);
        this.c.setLongClickable(false);
        TextView r14 = this.d;
        com.yy.hiyo.bbs.base.f r16 = com.yy.hiyo.bbs.base.f.a;
        r14.setText(r16.b(r15.getModifyTime()));
        String r17 = r16.a(r15.getLikeCnt());
        TextView r18 = this.b;
        if ("0".equals(r17) == false) goto L38;
        r17 = "";
    L38:
        r18.setText(r17);
        this.b.setOnClickListener(new c(this, r15));
        this.itemView.setOnClickListener(new d(this, r15));
        this.itemView.setOnLongClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.f(this, r15));
        this.f.setOnClickListener(new e(this, r15));
        com.yy.base.logger.m.l("ContentReplyViewHolder", "item: " + r15.getCommentId() + ", showHightLight: " + r15.showHightLight + ", showGray: " + r15.showGray, new Object[0]);
        if (r15.showHightLight == false) goto L43;
    L40:
        View r19 = this.itemView;
        int r20 = com.yy.base.utils.i.e("#fff9e8");
    L41:
        r19.setBackgroundColor(r20);
        return;
    L43:
        if (r15.showGray == true) goto L40;
        r19 = this.itemView;
        r20 = com.yy.base.utils.i.e("#ffffff");
        goto L41
    L14:
        if (r15.getCreatorUid() == null) goto L20;
        if (this.g.getCreatorUid() == null) goto L20;
        if (r15.getCreatorUid().longValue() != this.g.getCreatorUid().longValue()) goto L20;
        r8.setSpan(new com.yy.hiyo.bbs.widget.n(com.yy.base.utils.i.e("#FFF9EB"), com.yy.base.utils.i.e("#FFB802")), (x.b(r15.getCreatorNick(), 15) + " ").length(), (x.b(r15.getCreatorNick(), 15) + " ").length() + x0.k(R.string.short_tips_detail_author).length(), 33);
        goto L20
    L5:
        if (r15.getCreatorUid() == null) goto L11;
        if (this.g.getCreatorUid() == null) goto L11;
        if (r15.getCreatorUid().longValue() != this.g.getCreatorUid().longValue()) goto L11;
        r6 = r0 + " " + x0.k(R.string.short_tips_detail_author) + r5.getExpressionString(r15.getTextSection().getMTxt());
        r2 = (r0 + " " + x0.k(R.string.short_tips_detail_author)).length();
        goto L11
    }

    public void x(f r1) {
        this.i = r1;
    }
}
