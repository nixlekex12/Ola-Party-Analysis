package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameIdsByActiveRes extends AndroidMessage<GetGameIdsByActiveRes, Builder> {
    public static final ProtoAdapter<GetGameIdsByActiveRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameIdsByActiveRes> CREATOR = null;
    public static final Long DEFAULT_GCLASSIFYTS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long GClassifyTs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> GameIdsByUid;

    @WireField(adapter = "net.ihago.rec.srv.home.ClassifyBanner#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Map<Integer, ClassifyBanner> OperationBanner;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> gameIds;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameIdsByActiveRes, Builder> {
        public long GClassifyTs;
        public List<String> GameIdsByUid;
        public Map<Integer, ClassifyBanner> OperationBanner;
        public List<String> gameIds;
        public Result result;

        public Builder() {
            this.gameIds = Internal.newMutableList();
            this.GameIdsByUid = Internal.newMutableList();
            this.OperationBanner = Internal.newMutableMap();
        }

        public Builder GClassifyTs(Long r3) {
            this.GClassifyTs = r3.longValue();
            return this;
        }

        public Builder GameIdsByUid(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.GameIdsByUid = r1;
            return this;
        }

        public Builder OperationBanner(Map<Integer, ClassifyBanner> r1) {
            Internal.checkElementsNotNull(r1);
            this.OperationBanner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameIdsByActiveRes build() {
            return new GetGameIdsByActiveRes(this.result, this.gameIds, this.GameIdsByUid, this.OperationBanner, Long.valueOf(this.GClassifyTs), super.buildUnknownFields());
        }

        public Builder gameIds(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameIds = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameIdsByActiveRes> r0 = ProtoAdapter.newMessageAdapter(GetGameIdsByActiveRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GCLASSIFYTS = 0L;
    }

    public GetGameIdsByActiveRes(Result r8, List<String> r9, List<String> r10, Map<Integer, ClassifyBanner> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGameIdsByActiveRes(Result r2, List<String> r3, List<String> r4, Map<Integer, ClassifyBanner> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.gameIds = Internal.immutableCopyOf("gameIds", r3);
        this.GameIdsByUid = Internal.immutableCopyOf("GameIdsByUid", r4);
        this.OperationBanner = Internal.immutableCopyOf("OperationBanner", r5);
        this.GClassifyTs = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameIdsByActiveRes) == true) goto L8;
        return false;
    L8:
        GetGameIdsByActiveRes r6 = (GetGameIdsByActiveRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.gameIds.equals(r6.gameIds) == false) goto L21;
        if (this.GameIdsByUid.equals(r6.GameIdsByUid) == false) goto L21;
        if (this.OperationBanner.equals(r6.OperationBanner) == false) goto L21;
        if (Internal.equals(this.GClassifyTs, r6.GClassifyTs) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.gameIds.hashCode()) * 37) + this.GameIdsByUid.hashCode()) * 37) + this.OperationBanner.hashCode()) * 37;
        Long r6 = this.GClassifyTs;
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
        r0.result = this.result;
        r0.gameIds = Internal.copyOf(this.gameIds);
        r0.GameIdsByUid = Internal.copyOf(this.GameIdsByUid);
        r0.OperationBanner = Internal.copyOf(this.OperationBanner);
        r0.GClassifyTs = this.GClassifyTs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
