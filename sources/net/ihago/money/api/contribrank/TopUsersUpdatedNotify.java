package net.ihago.money.api.contribrank;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TopUsersUpdatedNotify extends AndroidMessage<TopUsersUpdatedNotify, Builder> {
    public static final ProtoAdapter<TopUsersUpdatedNotify> ADAPTER = null;
    public static final Parcelable.Creator<TopUsersUpdatedNotify> CREATOR = null;
    public static final String DEFAULT_RID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> top_day_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> top_week_uids;

    public static final class Builder extends Message.Builder<TopUsersUpdatedNotify, Builder> {
        public String rid;
        public List<Long> top_day_uids;
        public List<Long> top_week_uids;

        public Builder() {
            this.top_day_uids = Internal.newMutableList();
            this.top_week_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TopUsersUpdatedNotify build() {
            return new TopUsersUpdatedNotify(this.rid, this.top_day_uids, this.top_week_uids, super.buildUnknownFields());
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder top_day_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_day_uids = r1;
            return this;
        }

        public Builder top_week_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_week_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TopUsersUpdatedNotify> r0 = ProtoAdapter.newMessageAdapter(TopUsersUpdatedNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TopUsersUpdatedNotify(String r2, List<Long> r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TopUsersUpdatedNotify(String r2, List<Long> r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rid = r2;
        this.top_day_uids = Internal.immutableCopyOf("top_day_uids", r3);
        this.top_week_uids = Internal.immutableCopyOf("top_week_uids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TopUsersUpdatedNotify) == true) goto L8;
        return false;
    L8:
        TopUsersUpdatedNotify r6 = (TopUsersUpdatedNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L17;
        if (this.top_day_uids.equals(r6.top_day_uids) == false) goto L17;
        if (this.top_week_uids.equals(r6.top_week_uids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.top_day_uids.hashCode()) * 37) + this.top_week_uids.hashCode();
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
        r0.rid = this.rid;
        r0.top_day_uids = Internal.copyOf(this.top_day_uids);
        r0.top_week_uids = Internal.copyOf(this.top_week_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
