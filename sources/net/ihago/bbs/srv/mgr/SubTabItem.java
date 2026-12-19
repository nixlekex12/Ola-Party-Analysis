package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SubTabItem extends AndroidMessage<SubTabItem, Builder> {
    public static final ProtoAdapter<SubTabItem> ADAPTER = null;
    public static final Parcelable.Creator<SubTabItem> CREATOR = null;
    public static final String DEFAULT_BG_END_COLOR = "";
    public static final String DEFAULT_BG_START_COLOR = "";
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PRIORITY = null;
    public static final String DEFAULT_SVGA = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bg_end_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_start_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String svga;

    public static final class Builder extends Message.Builder<SubTabItem, Builder> {
        public String bg_end_color;
        public String bg_start_color;
        public String icon;
        public int id;
        public String name;
        public int priority;
        public String svga;

        public Builder() {
        }

        public Builder bg_end_color(String r1) {
            this.bg_end_color = r1;
            return this;
        }

        public Builder bg_start_color(String r1) {
            this.bg_start_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubTabItem build() {
            return new SubTabItem(Integer.valueOf(this.id), this.name, this.bg_start_color, this.bg_end_color, this.icon, this.svga, Integer.valueOf(this.priority), super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder priority(Integer r1) {
            this.priority = r1.intValue();
            return this;
        }

        public Builder svga(String r1) {
            this.svga = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SubTabItem> r0 = ProtoAdapter.newMessageAdapter(SubTabItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_PRIORITY = 0;
    }

    public SubTabItem(Integer r10, String r11, String r12, String r13, String r14, String r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SubTabItem(Integer r2, String r3, String r4, String r5, String r6, String r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.name = r3;
        this.bg_start_color = r4;
        this.bg_end_color = r5;
        this.icon = r6;
        this.svga = r7;
        this.priority = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubTabItem) == true) goto L8;
        return false;
    L8:
        SubTabItem r6 = (SubTabItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.bg_start_color, r6.bg_start_color) == false) goto L25;
        if (Internal.equals(this.bg_end_color, r6.bg_end_color) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.svga, r6.svga) == false) goto L25;
        if (Internal.equals(this.priority, r6.priority) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bg_start_color;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_end_color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.svga;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.priority;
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
        r0.id = this.id.intValue();
        r0.name = this.name;
        r0.bg_start_color = this.bg_start_color;
        r0.bg_end_color = this.bg_end_color;
        r0.icon = this.icon;
        r0.svga = this.svga;
        r0.priority = this.priority.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
