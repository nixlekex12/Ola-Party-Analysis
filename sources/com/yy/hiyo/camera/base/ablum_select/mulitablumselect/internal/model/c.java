package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import com.live.party.R;
import com.yy.base.utils.b1;
import com.yy.base.utils.w1;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.IncapableCause;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    private final Context a;
    private Set<Item> b;
    private int c;

    public c(Context r1) {
        this.a = r1;
    }

    private int f() {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r0 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b();
        int r1 = r0.f;
        if (r1 <= 0) goto L5;
        return r1;
    L5:
        int r2 = this.c;
        if (r2 != 1) goto L10;
        return r0.g;
    L10:
        if (r2 == 2) goto L12;
        return r1;
    L12:
        return r0.h;
    }

    private void l() {
        Iterator<Item> r0 = this.b.iterator();
        boolean r1 = false;
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L13;
        Item r3 = r0.next();
        if (r3.isImage() == false) goto L10;
        if (r1 == true) goto L10;
        r1 = true;
    L10:
        if (r3.isVideo() == false) goto L4;
        if (r2 == true) goto L4;
        r2 = true;
        goto L4
    L13:
        if (r1 == false) goto L17;
        if (r2 == false) goto L17;
        int r4 = 3;
    L16:
        this.c = r4;
        return;
    L17:
        if (r1 == false) goto L19;
        this.c = 1;
        return;
    L19:
        if (r2 == false) goto L30;
        r4 = 2;
        goto L16
    }

    public boolean a(Item r6) {
        if (n(r6) == true) goto L25;
        boolean r0 = this.b.add(r6);
        if (r0 == false) goto L23;
        int r1 = this.c;
        if (r1 != 0) goto L15;
        if (r6.isImage() == false) goto L12;
        this.c = 1;
        goto L23
    L12:
        if (r6.isVideo() == false) goto L23;
        this.c = 2;
        goto L23
    L15:
        if (r1 == 1) goto L17;
        if (r1 != 2) goto L23;
        if (r6.isImage() == false) goto L23;
    L18:
        this.c = 3;
        goto L23
    L17:
        if (r6.isVideo() == true) goto L18;
    L23:
        return r0;
    L25:
        throw new IllegalArgumentException("Can't select images and videos at the same time.");
    }

    public List<Item> b() {
        return new ArrayList(this.b);
    }

    public List<String> c() {
        ArrayList r0 = new ArrayList();
        Iterator<Item> r1 = this.b.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        Item r2 = r1.next();
        String r3 = w1.Q(this.a, r2.getContentUri());
        if (w1.j0(r3) == false) goto L4;
        if (b1.c() == false) goto L12;
        if (w1.m0(r3) == true) goto L12;
        r0.add(r2.getContentUri().toString());
    L12:
        r0.add(r3);
        goto L4
    L13:
        return r0;
    }

    public int d(Item r3) {
        int r4 = new ArrayList(this.b).indexOf(r3);
        if (r4 != (-1)) goto L6;
        return Integer.MIN_VALUE;
    L6:
        return r4 + 1;
    }

    public int e() {
        return this.b.size();
    }

    public Bundle g(Item r5) {
        Bundle r0 = new Bundle();
        ArrayList<? extends Parcelable> r1 = new ArrayList(this.b);
        r0.putParcelableArrayList("state_selection", r1);
        r0.putInt("state_collection_type", this.c);
        r0.putInt("cur_select_position", r1.indexOf(r5));
        return r0;
    }

    public IncapableCause h(Item r7) {
        if (r7.isImage() == false) goto L9;
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.a(r7.size) <= com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().r) goto L9;
        return new IncapableCause(this.a.getResources().getString(R.string.error_over_original_size, new Object[]{Integer.valueOf(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().r)}));
    L9:
        if (j() == false) goto L18;
        int r8 = f();
        String r9 = this.a.getResources().getString(R.string.error_over_count, new Object[]{Integer.valueOf(r8)});     // Catch: NoClassDefFoundError -> L13 Resources.NotFoundException -> L14
    L16:
        return new IncapableCause(r9);
    L14:
        r9 = this.a.getString(R.string.error_over_count, new Object[]{Integer.valueOf(r8)});
    L13:
        r9 = this.a.getString(R.string.error_over_count, new Object[]{Integer.valueOf(r8)});
        goto L16
    L18:
        if (n(r7) == false) goto L22;
        return new IncapableCause(this.a.getString(R.string.error_type_conflict));
    L22:
        return com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.b(this.a, r7);
    }

    public boolean i(Item r2) {
        return this.b.contains(r2);
    }

    public boolean j() {
        if (this.b.size() != f()) goto L5;
        return true;
    L5:
        return false;
    }

    public void k(Bundle r3) {
        if (r3 != null) goto L4;
        this.b = new LinkedHashSet();
        return;
    L4:
        this.b = new LinkedHashSet(r3.getParcelableArrayList("state_selection"));
        this.c = r3.getInt("state_collection_type", 0);
    }

    public boolean m(Item r3) {
        boolean r4 = this.b.remove(r3);
        if (r4 == true) goto L5;
    L10:
        return r4;
    L5:
        if (this.b.size() != 0) goto L8;
        this.c = 0;
        goto L10
    L8:
        if (this.c != 3) goto L10;
        l();
        goto L10
    }

    public boolean n(Item r5) {
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().b == true) goto L5;
    L15:
        return false;
    L5:
        if (r5.isImage() == false) goto L10;
        int r0 = this.c;
        if (r0 == 2) goto L17;
        if (r0 != 3) goto L10;
        return true;
    L17:
        return true;
    L10:
        if (r5.isVideo() == false) goto L15;
        int r6 = this.c;
        if (r6 == 1) goto L19;
        if (r6 != 3) goto L15;
        return true;
    L19:
        return true;
    }
}
