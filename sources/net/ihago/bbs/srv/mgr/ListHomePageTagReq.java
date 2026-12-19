package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListHomePageTagReq extends AndroidMessage<ListHomePageTagReq, Builder> {
    public static final ProtoAdapter<ListHomePageTagReq> ADAPTER = null;
    public static final Parcelable.Creator<ListHomePageTagReq> CREATOR = null;
    public static final Integer DEFAULT_BBS_HOME_ADJUST_AB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer bbs_home_adjust_ab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    public static final class Builder extends Message.Builder<ListHomePageTagReq, Builder> {
        public int bbs_home_adjust_ab;
        public List<String> ids;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        public Builder bbs_home_adjust_ab(Integer r1) {
            this.bbs_home_adjust_ab = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListHomePageTagReq build() {
            return new ListHomePageTagReq(this.ids, Integer.valueOf(this.bbs_home_adjust_ab), super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListHomePageTagReq> r0 = ProtoAdapter.newMessageAdapter(ListHomePageTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BBS_HOME_ADJUST_AB = 0;
    }

    public ListHomePageTagReq(List<String> r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ListHomePageTagReq(List<String> r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.bbs_home_adjust_ab = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListHomePageTagReq) == true) goto L8;
        return false;
    L8:
        ListHomePageTagReq r6 = (ListHomePageTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L15;
        if (Internal.equals(this.bbs_home_adjust_ab, r6.bbs_home_adjust_ab) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        Integer r2 = this.bbs_home_adjust_ab;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.ids = Internal.copyOf(this.ids);
        r0.bbs_home_adjust_ab = this.bbs_home_adjust_ab.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
