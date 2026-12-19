package net.ihago.medal.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MedalInfo extends AndroidMessage<MedalInfo, Builder> {
    public static final ProtoAdapter<MedalInfo> ADAPTER = null;
    public static final Parcelable.Creator<MedalInfo> CREATOR = null;
    public static final Integer DEFAULT_ID = null;
    public static final Integer DEFAULT_LEVEL = null;
    public static final Integer DEFAULT_MEDAL_TYPE = null;
    public static final Integer DEFAULT_POSITION = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer medal_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<MedalInfo, Builder> {
        public int id;
        public int level;
        public int medal_type;
        public int position;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MedalInfo build() {
            return new MedalInfo(Integer.valueOf(this.id), this.url, Integer.valueOf(this.medal_type), Integer.valueOf(this.level), Integer.valueOf(this.position), super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder medal_type(Integer r1) {
            this.medal_type = r1.intValue();
            return this;
        }

        public Builder position(Integer r1) {
            this.position = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MedalInfo> r0 = ProtoAdapter.newMessageAdapter(MedalInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_MEDAL_TYPE = 0;
        DEFAULT_LEVEL = 0;
        DEFAULT_POSITION = 0;
    }

    public MedalInfo(Integer r8, String r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MedalInfo(Integer r2, String r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.url = r3;
        this.medal_type = r4;
        this.level = r5;
        this.position = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MedalInfo) == true) goto L8;
        return false;
    L8:
        MedalInfo r6 = (MedalInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.medal_type, r6.medal_type) == false) goto L21;
        if (Internal.equals(this.level, r6.level) == false) goto L21;
        if (Internal.equals(this.position, r6.position) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.medal_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.position;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.url = this.url;
        r0.medal_type = this.medal_type.intValue();
        r0.level = this.level.intValue();
        r0.position = this.position.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
