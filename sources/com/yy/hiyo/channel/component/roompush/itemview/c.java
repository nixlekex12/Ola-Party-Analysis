package com.yy.hiyo.channel.component.roompush.itemview;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import java.util.Iterator;
import net.ihago.money.api.broadcast.BroadCastPayloadType;

/* JADX INFO: loaded from: classes6.dex */
public class c extends a implements View.OnClickListener {
    private Context d;
    private YYTextView f;
    private YYImageView g;
    private HeadFrameImageView h;
    private RecycleImageView i;
    private com.yy.hiyo.channel.component.roompush.bean.b j;
    private com.yy.hiyo.channel.component.roompush.callback.a k;

    public c(Context r1, com.yy.hiyo.channel.component.roompush.bean.b r2, com.yy.hiyo.channel.component.roompush.callback.a r3) {
        super(r1, r2);
        this.d = r1;
        this.j = r2;
        this.k = r3;
        z();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A(com.yy.hiyo.channel.component.roompush.bean.d r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        String r0 = r8.a();
        if (r8.c() != null) goto L7;
    L28:
        this.f.setText(r0);
        return;
    L7:
        if (r8.c().isEmpty() == true) goto L28;
        SpannableStringBuilder r1 = new SpannableStringBuilder(r0);
        Iterator<com.yy.hiyo.channel.component.roompush.bean.d.a> r2 = r8.c().iterator();
    L10:
        if (r2.hasNext() == false) goto L21;
        com.yy.hiyo.channel.component.roompush.bean.d.a r3 = r2.next();
        String r4 = r3.b();
        String r5 = r3.c();
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (TextUtils.isEmpty(r5) == true) goto L10;
        int r6 = r0.indexOf(r4);
        if (r6 < 0) goto L10;
        r1.replace(r6, r4.length() + r6, r5);
        r1.setSpan(new ForegroundColorSpan(i.e(r3.a())), r6, r5.length() + r6, 17);
        goto L10
    L21:
        if (TextUtils.isEmpty(r1) == true) goto L39;
        this.f.setText(r1);
        if (TextUtils.isEmpty(r8.b()) == true) goto L26;
        this.f.setTextColor(i.e(r8.b()));
    L26:
        if (r8.d() == 10) goto L40;
        this.f.setTextSize(r8.d());
        return;
    L40:
        return;
    }

    private void z() {
        View.inflate(this.d, getLayoutId(), this);
        this.f = (YYTextView) findViewById(R.id.tv_content);
        this.g = (YYImageView) findViewById(R.id.iv_arrow);
        this.i = (RecycleImageView) findViewById(R.id.left_img);
        this.h = (HeadFrameImageView) findViewById(R.id.iv_avatar);
        findViewById(R.id.root).setOnClickListener(this);
        u();
    }

    public int getLayoutId() {
        return R.layout.layout_roompush_type_2_channel;
    }

    @Override // com.yy.hiyo.channel.component.roompush.itemview.a, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.root) goto L8;
        com.yy.hiyo.channel.component.roompush.callback.a r3 = this.k;
        if (r3 == null) goto L9;
        r3.j2(this.j);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.roompush.itemview.a
    public void u() {
        super.u();
        com.yy.hiyo.channel.component.roompush.bean.b r0 = this.j;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.x() != BroadCastPayloadType.kBroadCastPayloadWebJump.getValue()) goto L8;
    L11:
        this.g.setVisibility(0);
    L13:
        if (this.j.C() != null) goto L27;
        int r1 = i.e("#ffffff");
        if (p1.E(this.j.o()) == true) goto L17;
        r1 = i.e(this.j.o());
    L17:
        this.f.setTextColor(r1);
        String r2 = this.j.p();
        String r3 = this.j.w();
        if (TextUtils.isEmpty(r3) == false) goto L20;
    L22:
        int r4 = 0;
        int r5 = -1;
    L23:
        if (r5 == (-1)) goto L26;
        if (r4 <= 0) goto L26;
        SpannableString r6 = new SpannableString(r2);
        r6.setSpan(new ForegroundColorSpan(i.e("#FAFE00")), r5, r4 + r5, 17);
        this.f.setText(r6);
    L29:
        if (TextUtils.isEmpty(this.j.v()) == false) goto L31;
        ImageView r7 = this.h.getCircleImageView();
        StringBuilder r8 = new StringBuilder();
        String r9 = this.j.e();
    L32:
        r8.append(r9);
        r8.append(x1.s(75));
        g.Q(r7, r8.toString());
        this.f.setSelected(true);
        int r10 = p1.N(this.j.s());
        if (r10 <= 0) goto L36;
        this.h.setHeadFrame(((t) ServiceManagerProxy.d().U(t.class)).JD(r10));
        return;
    L36:
        return;
    L31:
        r7 = this.i;
        r8 = new StringBuilder();
        r9 = this.j.v();
    L26:
        this.f.setText(r2);
        goto L29
    L20:
        if (TextUtils.isEmpty(r2) == true) goto L22;
        r5 = r2.indexOf(r3);
        r4 = r3.length();
        goto L23
    L27:
        A(this.j.C());
        goto L29
    L8:
        if (this.j.x() == BroadCastPayloadType.kBroadCastPayloadVoiceChatInvite.getValue()) goto L11;
        this.g.setVisibility(8);
        goto L13
    }
}
