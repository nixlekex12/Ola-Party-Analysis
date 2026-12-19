package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BackgroundOverlayAttr extends AndroidMessage<BackgroundOverlayAttr, Builder> {
    public static final ProtoAdapter<BackgroundOverlayAttr> ADAPTER = null;
    public static final Parcelable.Creator<BackgroundOverlayAttr> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final Long DEFAULT_DISPLAY_SIZE = null;
    public static final String DEFAULT_FRAME_URL = "";
    public static final Long DEFAULT_OFFSET_X = null;
    public static final Long DEFAULT_OFFSET_Y = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long display_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String frame_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long offset_y;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<BackgroundOverlayAttr, Builder> {
        public String color;
        public long display_size;
        public String frame_url;
        public long offset_x;
        public long offset_y;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BackgroundOverlayAttr build() {
            return new BackgroundOverlayAttr(Integer.valueOf(this.type), this.frame_url, Long.valueOf(this.offset_x), Long.valueOf(this.offset_y), Long.valueOf(this.display_size), this.color, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder display_size(Long r3) {
            this.display_size = r3.longValue();
            return this;
        }

        public Builder frame_url(String r1) {
            this.frame_url = r1;
            return this;
        }

        public Builder offset_x(Long r3) {
            this.offset_x = r3.longValue();
            return this;
        }

        public Builder offset_y(Long r3) {
            this.offset_y = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BackgroundOverlayAttr> r0 = ProtoAdapter.newMessageAdapter(BackgroundOverlayAttr.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_OFFSET_X = 0L;
        DEFAULT_OFFSET_Y = 0L;
        DEFAULT_DISPLAY_SIZE = 0L;
    }

    public BackgroundOverlayAttr(Integer r9, String r10, Long r11, Long r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BackgroundOverlayAttr(Integer r2, String r3, Long r4, Long r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.frame_url = r3;
        this.offset_x = r4;
        this.offset_y = r5;
        this.display_size = r6;
        this.color = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BackgroundOverlayAttr) == true) goto L8;
        return false;
    L8:
        BackgroundOverlayAttr r6 = (BackgroundOverlayAttr) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.frame_url, r6.frame_url) == false) goto L23;
        if (Internal.equals(this.offset_x, r6.offset_x) == false) goto L23;
        if (Internal.equals(this.offset_y, r6.offset_y) == false) goto L23;
        if (Internal.equals(this.display_size, r6.display_size) == false) goto L23;
        if (Internal.equals(this.color, r6.color) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.frame_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.offset_x;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.offset_y;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.display_size;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.color;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.frame_url = this.frame_url;
        r0.offset_x = this.offset_x.longValue();
        r0.offset_y = this.offset_y.longValue();
        r0.display_size = this.display_size.longValue();
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
