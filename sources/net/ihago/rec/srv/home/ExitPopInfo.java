package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ExitPopInfo extends AndroidMessage<ExitPopInfo, Builder> {
    public static final ProtoAdapter<ExitPopInfo> ADAPTER = null;
    public static final Parcelable.Creator<ExitPopInfo> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_STRATEGY_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long strategy_id;

    public static final class Builder extends Message.Builder<ExitPopInfo, Builder> {
        public String gid;
        public long strategy_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExitPopInfo build() {
            return new ExitPopInfo(Long.valueOf(this.strategy_id), this.gid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder strategy_id(Long r3) {
            this.strategy_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExitPopInfo> r0 = ProtoAdapter.newMessageAdapter(ExitPopInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STRATEGY_ID = 0L;
    }

    public ExitPopInfo(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ExitPopInfo(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.strategy_id = r2;
        this.gid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExitPopInfo) == true) goto L8;
        return false;
    L8:
        ExitPopInfo r6 = (ExitPopInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.strategy_id, r6.strategy_id) == false) goto L15;
        if (Internal.equals(this.gid, r6.gid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.strategy_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.strategy_id = this.strategy_id.longValue();
        r0.gid = this.gid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
