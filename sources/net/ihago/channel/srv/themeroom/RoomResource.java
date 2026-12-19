package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomResource extends AndroidMessage<RoomResource, Builder> {
    public static final ProtoAdapter<RoomResource> ADAPTER = null;
    public static final Parcelable.Creator<RoomResource> CREATOR = null;
    public static final String DEFAULT_RECTANGLE_BG = "";
    public static final String DEFAULT_SQUARE_BG = "";
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String rectangle_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String square_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_lv;

    public static final class Builder extends Message.Builder<RoomResource, Builder> {
        public String rectangle_bg;
        public String square_bg;
        public int theme_id;
        public int theme_lv;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomResource build() {
            return new RoomResource(Integer.valueOf(this.theme_id), Integer.valueOf(this.theme_lv), this.square_bg, this.rectangle_bg, super.buildUnknownFields());
        }

        public Builder rectangle_bg(String r1) {
            this.rectangle_bg = r1;
            return this;
        }

        public Builder square_bg(String r1) {
            this.square_bg = r1;
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_lv(Integer r1) {
            this.theme_lv = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomResource> r0 = ProtoAdapter.newMessageAdapter(RoomResource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_LV = 0;
    }

    public RoomResource(Integer r7, Integer r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RoomResource(Integer r2, Integer r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.theme_id = r2;
        this.theme_lv = r3;
        this.square_bg = r4;
        this.rectangle_bg = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomResource) == true) goto L8;
        return false;
    L8:
        RoomResource r6 = (RoomResource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L19;
        if (Internal.equals(this.theme_lv, r6.theme_lv) == false) goto L19;
        if (Internal.equals(this.square_bg, r6.square_bg) == false) goto L19;
        if (Internal.equals(this.rectangle_bg, r6.rectangle_bg) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.theme_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.square_bg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rectangle_bg;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_id = this.theme_id.intValue();
        r0.theme_lv = this.theme_lv.intValue();
        r0.square_bg = this.square_bg;
        r0.rectangle_bg = this.rectangle_bg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
