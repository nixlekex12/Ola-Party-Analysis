package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IconEntry extends AndroidMessage<IconEntry, Builder> {
    public static final ProtoAdapter<IconEntry> ADAPTER = null;
    public static final Parcelable.Creator<IconEntry> CREATOR = null;
    public static final String DEFAULT_BANNER_IMG = "";
    public static final Long DEFAULT_FRESH_T = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_MULTI_ICON = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String banner_img;

    @WireField(adapter = "net.ihago.base.api.entry.Bubble#ADAPTER", tag = 20)
    public final Bubble bubble;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long fresh_t;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String multi_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<IconEntry, Builder> {
        public String banner_img;
        public Bubble bubble;
        public long fresh_t;
        public String icon;
        public String id;
        public String multi_icon;
        public String url;

        public Builder() {
        }

        public Builder banner_img(String r1) {
            this.banner_img = r1;
            return this;
        }

        public Builder bubble(Bubble r1) {
            this.bubble = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IconEntry build() {
            return new IconEntry(this.id, this.icon, this.url, Long.valueOf(this.fresh_t), this.banner_img, this.multi_icon, this.bubble, super.buildUnknownFields());
        }

        public Builder fresh_t(Long r3) {
            this.fresh_t = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder multi_icon(String r1) {
            this.multi_icon = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IconEntry> r0 = ProtoAdapter.newMessageAdapter(IconEntry.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRESH_T = 0L;
    }

    public IconEntry(String r10, String r11, String r12, Long r13, String r14, String r15, Bubble r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IconEntry(String r2, String r3, String r4, Long r5, String r6, String r7, Bubble r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.icon = r3;
        this.url = r4;
        this.fresh_t = r5;
        this.banner_img = r6;
        this.multi_icon = r7;
        this.bubble = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IconEntry) == true) goto L8;
        return false;
    L8:
        IconEntry r6 = (IconEntry) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.url, r6.url) == false) goto L25;
        if (Internal.equals(this.fresh_t, r6.fresh_t) == false) goto L25;
        if (Internal.equals(this.banner_img, r6.banner_img) == false) goto L25;
        if (Internal.equals(this.multi_icon, r6.multi_icon) == false) goto L25;
        if (Internal.equals(this.bubble, r6.bubble) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.fresh_t;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.banner_img;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.multi_icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Bubble r21 = this.bubble;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.icon = this.icon;
        r0.url = this.url;
        r0.fresh_t = this.fresh_t.longValue();
        r0.banner_img = this.banner_img;
        r0.multi_icon = this.multi_icon;
        r0.bubble = this.bubble;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
