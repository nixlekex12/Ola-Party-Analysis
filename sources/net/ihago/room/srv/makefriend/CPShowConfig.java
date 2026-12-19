package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CPShowConfig extends AndroidMessage<CPShowConfig, Builder> {
    public static final ProtoAdapter<CPShowConfig> ADAPTER = null;
    public static final Parcelable.Creator<CPShowConfig> CREATOR = null;
    public static final Integer DEFAULT_LEVEL = null;
    public static final Long DEFAULT_LEVEL_CP = null;
    public static final String DEFAULT_PREVIEW_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long level_cp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String preview_url;

    public static final class Builder extends Message.Builder<CPShowConfig, Builder> {
        public int level;
        public long level_cp;
        public String preview_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CPShowConfig build() {
            return new CPShowConfig(Integer.valueOf(this.level), this.preview_url, Long.valueOf(this.level_cp), super.buildUnknownFields());
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder level_cp(Long r3) {
            this.level_cp = r3.longValue();
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CPShowConfig> r0 = ProtoAdapter.newMessageAdapter(CPShowConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_LEVEL_CP = 0L;
    }

    public CPShowConfig(Integer r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CPShowConfig(Integer r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.level = r2;
        this.preview_url = r3;
        this.level_cp = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CPShowConfig) == true) goto L8;
        return false;
    L8:
        CPShowConfig r6 = (CPShowConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L17;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L17;
        if (Internal.equals(this.level_cp, r6.level_cp) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.preview_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.level_cp;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.preview_url = this.preview_url;
        r0.level_cp = this.level_cp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
