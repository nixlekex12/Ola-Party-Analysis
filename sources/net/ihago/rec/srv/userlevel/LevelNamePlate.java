package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelNamePlate extends AndroidMessage<LevelNamePlate, Builder> {
    public static final ProtoAdapter<LevelNamePlate> ADAPTER = null;
    public static final Parcelable.Creator<LevelNamePlate> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String text;

    public static final class Builder extends Message.Builder<LevelNamePlate, Builder> {
        public String bg_url;
        public String icon_url;
        public int level;
        public String text;

        public Builder() {
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelNamePlate build() {
            return new LevelNamePlate(Integer.valueOf(this.level), this.bg_url, this.icon_url, this.text, super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LevelNamePlate> r0 = ProtoAdapter.newMessageAdapter(LevelNamePlate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
    }

    public LevelNamePlate(Integer r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LevelNamePlate(Integer r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.level = r2;
        this.bg_url = r3;
        this.icon_url = r4;
        this.text = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelNamePlate) == true) goto L8;
        return false;
    L8:
        LevelNamePlate r6 = (LevelNamePlate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L19;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.text;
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
        r0.level = this.level.intValue();
        r0.bg_url = this.bg_url;
        r0.icon_url = this.icon_url;
        r0.text = this.text;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
