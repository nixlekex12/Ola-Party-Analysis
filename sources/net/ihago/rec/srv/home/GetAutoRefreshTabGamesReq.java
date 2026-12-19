package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAutoRefreshTabGamesReq extends AndroidMessage<GetAutoRefreshTabGamesReq, Builder> {
    public static final ProtoAdapter<GetAutoRefreshTabGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetAutoRefreshTabGamesReq> CREATOR = null;
    public static final Long DEFAULT_TID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> clickedGids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> originGids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> showedGids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tid;

    public static final class Builder extends Message.Builder<GetAutoRefreshTabGamesReq, Builder> {
        public List<String> clickedGids;
        public List<String> originGids;
        public List<String> showedGids;
        public long tid;

        public Builder() {
            this.showedGids = Internal.newMutableList();
            this.clickedGids = Internal.newMutableList();
            this.originGids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAutoRefreshTabGamesReq build() {
            return new GetAutoRefreshTabGamesReq(Long.valueOf(this.tid), this.showedGids, this.clickedGids, this.originGids, super.buildUnknownFields());
        }

        public Builder clickedGids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.clickedGids = r1;
            return this;
        }

        public Builder originGids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.originGids = r1;
            return this;
        }

        public Builder showedGids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.showedGids = r1;
            return this;
        }

        public Builder tid(Long r3) {
            this.tid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAutoRefreshTabGamesReq> r0 = ProtoAdapter.newMessageAdapter(GetAutoRefreshTabGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0L;
    }

    public GetAutoRefreshTabGamesReq(Long r7, List<String> r8, List<String> r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAutoRefreshTabGamesReq(Long r2, List<String> r3, List<String> r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tid = r2;
        this.showedGids = Internal.immutableCopyOf("showedGids", r3);
        this.clickedGids = Internal.immutableCopyOf("clickedGids", r4);
        this.originGids = Internal.immutableCopyOf("originGids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAutoRefreshTabGamesReq) == true) goto L8;
        return false;
    L8:
        GetAutoRefreshTabGamesReq r6 = (GetAutoRefreshTabGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L19;
        if (this.showedGids.equals(r6.showedGids) == false) goto L19;
        if (this.clickedGids.equals(r6.clickedGids) == false) goto L19;
        if (this.originGids.equals(r6.originGids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.showedGids.hashCode()) * 37) + this.clickedGids.hashCode()) * 37) + this.originGids.hashCode();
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
        r0.tid = this.tid.longValue();
        r0.showedGids = Internal.copyOf(this.showedGids);
        r0.clickedGids = Internal.copyOf(this.clickedGids);
        r0.originGids = Internal.copyOf(this.originGids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
