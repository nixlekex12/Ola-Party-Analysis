package com.yy.hiyo.channel.component.profile.entranceshow.data;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.inshow.InShowResourceUrl;
import net.ihago.money.api.inshow.InshowConf;

/* JADX INFO: loaded from: classes6.dex */
public class EntranceShowConfigBean {
    private int a;
    private InshowType b;
    private int c;
    private String d;
    private String e;
    private int f;
    private int g;
    private String h;
    private ShowType i;
    private String j;
    private String k;
    private SparseArray<InShowResourceUrl> l;
    private boolean m;

    public static final enum InshowType extends Enum<InshowType> {
        private static final /* synthetic */ InshowType[] $VALUES = null;
        public static final InshowType ACTIVITY = null;
        public static final InshowType NONE = null;

        static {
            InshowType r0 = new InshowType("NONE", 0);
            NONE = r0;
            InshowType r1 = new InshowType("ACTIVITY", 1);
            ACTIVITY = r1;
            $VALUES = new InshowType[]{r0, r1};
        }

        private InshowType(String r1, int r2) {
            super(r1, r2);
        }

        public static InshowType to(int r1) {
            if (r1 == 1) goto L7;
            return NONE;
        L7:
            return ACTIVITY;
        }

        public static InshowType valueOf(String r1) {
            return (InshowType) Enum.valueOf(InshowType.class, r1);
        }

        public static InshowType[] values() {
            return (InshowType[]) $VALUES.clone();
        }
    }

    public static final enum ShowType extends Enum<ShowType> {
        private static final /* synthetic */ ShowType[] $VALUES = null;

        @Deprecated
        public static final ShowType ShowTypeBigArea = null;
        public static final ShowType ShowTypeBigMount = null;
        public static final ShowType ShowTypeDynamicInShow = null;
        public static final ShowType ShowTypeFullScreenMount = null;
        public static final ShowType ShowTypeMount = null;
        public static final ShowType ShowTypeNone = null;

        @Deprecated
        public static final ShowType ShowTypeSide = null;
        public static final ShowType ShowTypeStaticInShow = null;

        static {
            ShowType r0 = new ShowType("ShowTypeNone", 0);
            ShowTypeNone = r0;
            ShowType r1 = new ShowType("ShowTypeSide", 1);
            ShowTypeSide = r1;
            ShowType r3 = new ShowType("ShowTypeBigArea", 2);
            ShowTypeBigArea = r3;
            ShowType r5 = new ShowType("ShowTypeMount", 3);
            ShowTypeMount = r5;
            ShowType r7 = new ShowType("ShowTypeBigMount", 4);
            ShowTypeBigMount = r7;
            ShowType r9 = new ShowType("ShowTypeFullScreenMount", 5);
            ShowTypeFullScreenMount = r9;
            ShowType r11 = new ShowType("ShowTypeDynamicInShow", 6);
            ShowTypeDynamicInShow = r11;
            ShowType r13 = new ShowType("ShowTypeStaticInShow", 7);
            ShowTypeStaticInShow = r13;
            $VALUES = new ShowType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        }

        private ShowType(String r1, int r2) {
            super(r1, r2);
        }

        public static ShowType to(int r0) {
            switch(r0) {
                case 1: goto L18;
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L12;
                case 5: goto L10;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L4;
            };
        L4:
            return ShowTypeNone;
        L6:
            return ShowTypeStaticInShow;
        L8:
            return ShowTypeDynamicInShow;
        L10:
            return ShowTypeFullScreenMount;
        L12:
            return ShowTypeBigMount;
        L14:
            return ShowTypeMount;
        L16:
            return ShowTypeBigArea;
        L18:
            return ShowTypeSide;
        }

        public static ShowType valueOf(String r1) {
            return (ShowType) Enum.valueOf(ShowType.class, r1);
        }

        public static ShowType[] values() {
            return (ShowType[]) $VALUES.clone();
        }
    }

    public static class a {
        int a;
        InshowType b;
        int c;
        String d;
        String e;
        int f;
        int g;
        String h;
        String i;
        ShowType j;
        String k;
        List<InShowResourceUrl> l;
        boolean m;

        public a() {
        }

        public a a(String r1) {
            this.k = r1;
            return this;
        }

        public a b(String r1) {
            this.i = r1;
            return this;
        }

        public EntranceShowConfigBean c() {
            return new EntranceShowConfigBean(this);
        }

        public a d(int r1) {
            this.f = r1;
            return this;
        }

        public a e(int r1) {
            this.a = r1;
            return this;
        }

        public a f(InshowType r1) {
            this.b = r1;
            return this;
        }

        public a g(String r1) {
            this.e = r1;
            return this;
        }

        public a h(List<InShowResourceUrl> r1) {
            this.l = r1;
            return this;
        }

        public a i(boolean r1) {
            this.m = r1;
            return this;
        }

        public a j(ShowType r1) {
            this.j = r1;
            return this;
        }

        public a k(String r1) {
            this.h = r1;
            return this;
        }

        public a l(String r1) {
            this.d = r1;
            return this;
        }

        public a m(int r1) {
            this.c = r1;
            return this;
        }

        public a n(int r1) {
            this.g = r1;
            return this;
        }
    }

    public EntranceShowConfigBean(a r4) {
        this.l = new SparseArray(4);
        this.a = r4.a;
        this.b = r4.b;
        this.c = r4.c;
        this.d = r4.d;
        this.e = r4.e;
        this.f = r4.f;
        this.g = r4.g;
        this.h = r4.h;
        this.j = r4.i;
        this.k = r4.k;
        this.i = r4.j;
        this.m = r4.m;
        List<InShowResourceUrl> r5 = r4.l;
        if (r5 == null) goto L8;
        Iterator<InShowResourceUrl> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        InShowResourceUrl r0 = r6.next();
        this.l.put(r0.resource_type.intValue(), r0);
        goto L6
    L10:
        return;
    }

    public static a g() {
        return new a();
    }

    public static EntranceShowConfigBean h(InshowConf r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        return g().e(r2.id.intValue()).f(InshowType.to(r2.getInshow_typeValue())).m(r2.valid_secs.intValue()).l(r2.url).g(r2.mirror_url).d(r2.height.intValue()).n(r2.width.intValue()).k(r2.uri).i(r2.shake.booleanValue()).b(r2.backup_url).a(r2.background_url).j(ShowType.to(r2.getShow_typeValue())).h(r2.resource_urls).c();
    }

    public static List<EntranceShowConfigBean> i(List<InshowConf> r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.size() == 0) goto L14;
        ArrayList r0 = new ArrayList(r3.size());
        int r1 = 0;
    L8:
        if (r1 >= r3.size()) goto L10;
        r0.add(h(r3.get(r1)));
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    L14:
        return null;
    }

    public String a() {
        return this.k;
    }

    public int b() {
        return this.a;
    }

    public SparseArray<InShowResourceUrl> c() {
        return this.l;
    }

    public ShowType d() {
        return this.i;
    }

    public String e() {
        return this.d;
    }

    public boolean f() {
        return this.m;
    }
}
