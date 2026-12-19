package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OperateGamesTabInfo extends AndroidMessage<OperateGamesTabInfo, Builder> {
    public static final ProtoAdapter<OperateGamesTabInfo> ADAPTER = null;
    public static final Parcelable.Creator<OperateGamesTabInfo> CREATOR = null;
    public static final Long DEFAULT_TID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.game.srv.gameinfo.OperateGamesItemInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<OperateGamesItemInfo> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tid;

    public static final class Builder extends Message.Builder<OperateGamesTabInfo, Builder> {
        public List<OperateGamesItemInfo> items;
        public long tid;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OperateGamesTabInfo build() {
            return new OperateGamesTabInfo(Long.valueOf(this.tid), this.items, super.buildUnknownFields());
        }

        public Builder items(List<OperateGamesItemInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder tid(Long r3) {
            this.tid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OperateGamesTabInfo> r0 = ProtoAdapter.newMessageAdapter(OperateGamesTabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0L;
    }

    public OperateGamesTabInfo(Long r2, List<OperateGamesItemInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public OperateGamesTabInfo(Long r2, List<OperateGamesItemInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tid = r2;
        this.items = Internal.immutableCopyOf("items", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OperateGamesTabInfo) == true) goto L8;
        return false;
    L8:
        OperateGamesTabInfo r6 = (OperateGamesTabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L15;
        if (this.items.equals(r6.items) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.items.hashCode();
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
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
