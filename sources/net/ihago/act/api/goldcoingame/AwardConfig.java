package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AwardConfig extends AndroidMessage<AwardConfig, Builder> {
    public static final ProtoAdapter<AwardConfig> ADAPTER = null;
    public static final Parcelable.Creator<AwardConfig> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoAward#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Map<Integer, LottoAward> award_info;

    public static final class Builder extends Message.Builder<AwardConfig, Builder> {
        public Map<Integer, LottoAward> award_info;

        public Builder() {
            this.award_info = Internal.newMutableMap();
        }

        public Builder award_info(Map<Integer, LottoAward> r1) {
            Internal.checkElementsNotNull(r1);
            this.award_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardConfig build() {
            return new AwardConfig(this.award_info, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AwardConfig> r0 = ProtoAdapter.newMessageAdapter(AwardConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AwardConfig(Map<Integer, LottoAward> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AwardConfig(Map<Integer, LottoAward> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.award_info = Internal.immutableCopyOf("award_info", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardConfig) == true) goto L8;
        return false;
    L8:
        AwardConfig r6 = (AwardConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.award_info.equals(r6.award_info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.award_info.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.award_info = Internal.copyOf(this.award_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
