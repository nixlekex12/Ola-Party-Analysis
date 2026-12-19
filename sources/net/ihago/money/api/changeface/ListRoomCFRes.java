package net.ihago.money.api.changeface;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListRoomCFRes extends AndroidMessage<ListRoomCFRes, Builder> {
    public static final ProtoAdapter<ListRoomCFRes> ADAPTER = null;
    public static final Parcelable.Creator<ListRoomCFRes> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_NOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "net.ihago.money.api.changeface.UserCFItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserCFItem> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long now;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ListRoomCFRes, Builder> {
        public String jump_url;
        public List<UserCFItem> list;
        public long now;
        public Result result;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListRoomCFRes build() {
            return new ListRoomCFRes(this.result, this.list, Long.valueOf(this.now), this.jump_url, super.buildUnknownFields());
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder list(List<UserCFItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder now(Long r3) {
            this.now = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListRoomCFRes> r0 = ProtoAdapter.newMessageAdapter(ListRoomCFRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOW = 0L;
    }

    public ListRoomCFRes(Result r7, List<UserCFItem> r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ListRoomCFRes(Result r2, List<UserCFItem> r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.now = r4;
        this.jump_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListRoomCFRes) == true) goto L8;
        return false;
    L8:
        ListRoomCFRes r6 = (ListRoomCFRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.list.equals(r6.list) == false) goto L19;
        if (Internal.equals(this.now, r6.now) == false) goto L19;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.list.hashCode()) * 37;
        Long r6 = this.now;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.jump_url;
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
        r0.result = this.result;
        r0.list = Internal.copyOf(this.list);
        r0.now = this.now.longValue();
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
