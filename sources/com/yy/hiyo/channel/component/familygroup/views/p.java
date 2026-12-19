package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class p {

    @NotNull
    private final Context a;

    @Nullable
    private final ViewGroup b;

    @Nullable
    private final MyJoinChannelItem c;
    private final long d;

    @Nullable
    private View e;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private YYTextView g;

    public p(@NotNull Context r2, @Nullable ViewGroup r3, @Nullable MyJoinChannelItem r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    protected final YYTextView a() {
        return this.g;
    }

    @Nullable
    public View b() {
        if (this.e != null) goto L35;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.channel_name_fliper, this.b, false);
        this.e = r0;
        String r1 = null;
        if (r0 == null) goto L7;
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.iv_entry);
    L8:
        this.f = r2;
        View r3 = this.e;
        if (r3 == null) goto L11;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.tv_content);
    L12:
        this.g = r4;
        c();
        YYTextView r5 = this.g;
        if (r5 == null) goto L27;
        long r6 = this.d;
        if (r6 <= 0) goto L22;
        Object[] r7 = new Object[1];
        if (r6 > 99) goto L20;
        String r8 = String.valueOf(r6);
    L21:
        r7[0] = r8;
        String r9 = x0.l(R.string.family_unread_count, r7);
    L26:
        r5.setText(r9);
        goto L27
    L20:
        r8 = "99+";
        goto L21
    L22:
        MyJoinChannelItem r10 = this.c;
        if (r10 == null) goto L25;
        r9 = r10.name;
        goto L26
    L25:
        r9 = null;
    L27:
        RecycleImageView r11 = this.f;
        MyJoinChannelItem r12 = this.c;
        if (r12 == null) goto L30;
        r1 = r12.channelAvatar;
    L30:
        com.yy.base.imageloader.g.R(r11, r1, R.drawable.channel_create_header);
        View r13 = this.e;
        if (r13 == null) goto L35;
        r13.setTag(this);
        goto L35
    L11:
        r4 = null;
        goto L12
    L7:
        r2 = null;
    L35:
        return this.e;
    }

    protected void c() {
    }
}
