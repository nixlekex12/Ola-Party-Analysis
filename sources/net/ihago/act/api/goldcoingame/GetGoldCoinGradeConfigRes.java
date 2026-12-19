package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGoldCoinGradeConfigRes extends AndroidMessage<GetGoldCoinGradeConfigRes, Builder> {
    public static final ProtoAdapter<GetGoldCoinGradeConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoldCoinGradeConfigRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinGradeConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GoldCoinGradeConfig> config;

    public static final class Builder extends Message.Builder<GetGoldCoinGradeConfigRes, Builder> {
        public List<GoldCoinGradeConfig> config;

        public Builder() {
            this.config = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoldCoinGradeConfigRes build() {
            return new GetGoldCoinGradeConfigRes(this.config, super.buildUnknownFields());
        }

        public Builder config(List<GoldCoinGradeConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.config = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoldCoinGradeConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetGoldCoinGradeConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGoldCoinGradeConfigRes(List<GoldCoinGradeConfig> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetGoldCoinGradeConfigRes(List<GoldCoinGradeConfig> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.config = Internal.immutableCopyOf("config", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoldCoinGradeConfigRes) == true) goto L8;
        return false;
    L8:
        GetGoldCoinGradeConfigRes r6 = (GetGoldCoinGradeConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.config.equals(r6.config) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.config.hashCode();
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
        r0.config = Internal.copyOf(this.config);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
