package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BarrageInfo extends AndroidMessage<BarrageInfo, Builder> {
    public static final ProtoAdapter<BarrageInfo> ADAPTER = null;
    public static final Parcelable.Creator<BarrageInfo> CREATOR = null;
    public static final String DEFAULT_TEAM = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> multi_barrage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String team;

    public static final class Builder extends Message.Builder<BarrageInfo, Builder> {
        public Map<String, String> multi_barrage;
        public String team;

        public Builder() {
            this.multi_barrage = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BarrageInfo build() {
            return new BarrageInfo(this.team, this.multi_barrage, super.buildUnknownFields());
        }

        public Builder multi_barrage(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.multi_barrage = r1;
            return this;
        }

        public Builder team(String r1) {
            this.team = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BarrageInfo> r0 = ProtoAdapter.newMessageAdapter(BarrageInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BarrageInfo(String r2, Map<String, String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BarrageInfo(String r2, Map<String, String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.team = r2;
        this.multi_barrage = Internal.immutableCopyOf("multi_barrage", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BarrageInfo) == true) goto L8;
        return false;
    L8:
        BarrageInfo r6 = (BarrageInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.team, r6.team) == false) goto L15;
        if (this.multi_barrage.equals(r6.multi_barrage) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.team;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.multi_barrage.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.team = this.team;
        r0.multi_barrage = Internal.copyOf(this.multi_barrage);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
