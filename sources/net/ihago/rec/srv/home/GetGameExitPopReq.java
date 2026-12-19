package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameExitPopReq extends AndroidMessage<GetGameExitPopReq, Builder> {
    public static final ProtoAdapter<GetGameExitPopReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameExitPopReq> CREATOR = null;
    public static final String DEFAULT_EXIT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String exit_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> inactive_gids;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    public static final class Builder extends Message.Builder<GetGameExitPopReq, Builder> {
        public String exit_gid;
        public List<String> inactive_gids;
        public Page page;

        public Builder() {
            this.inactive_gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameExitPopReq build() {
            return new GetGameExitPopReq(this.exit_gid, this.inactive_gids, this.page, super.buildUnknownFields());
        }

        public Builder exit_gid(String r1) {
            this.exit_gid = r1;
            return this;
        }

        public Builder inactive_gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.inactive_gids = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameExitPopReq> r0 = ProtoAdapter.newMessageAdapter(GetGameExitPopReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameExitPopReq(String r2, List<String> r3, Page r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameExitPopReq(String r2, List<String> r3, Page r4, ByteString r5) {
        super(ADAPTER, r5);
        this.exit_gid = r2;
        this.inactive_gids = Internal.immutableCopyOf("inactive_gids", r3);
        this.page = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameExitPopReq) == true) goto L8;
        return false;
    L8:
        GetGameExitPopReq r6 = (GetGameExitPopReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.exit_gid, r6.exit_gid) == false) goto L17;
        if (this.inactive_gids.equals(r6.inactive_gids) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.exit_gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.inactive_gids.hashCode()) * 37;
        Page r6 = this.page;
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
        r0.exit_gid = this.exit_gid;
        r0.inactive_gids = Internal.copyOf(this.inactive_gids);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
