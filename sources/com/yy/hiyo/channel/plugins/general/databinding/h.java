package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.general.party.panel.room.CreatePartyBtn;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CreatePartyBtn c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    private h(@NonNull View r1, @NonNull YYTextView r2, @NonNull CreatePartyBtn r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static h a(@NonNull View r11) {
        int r0 = R.id.createPartyTip;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.createPartyTip);
        if (r4 == null) goto L19;
        r0 = R.id.createPartyView;
        CreatePartyBtn r5 = (CreatePartyBtn) androidx.viewbinding.b.a(r11, R.id.createPartyView);
        if (r5 == null) goto L19;
        r0 = R.id.noCreatePartyView;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.noCreatePartyView);
        if (r6 == null) goto L19;
        r0 = R.id.partyIcon1;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.partyIcon1);
        if (r7 == null) goto L19;
        r0 = R.id.partyIcon2;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.partyIcon2);
        if (r8 == null) goto L19;
        r0 = R.id.partyIcon3;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.partyIcon3);
        if (r9 == null) goto L19;
        r0 = R.id.partyIcon4;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.partyIcon4);
        if (r10 == null) goto L19;
        return new h(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_empty_party_room_page, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
