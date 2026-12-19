package net.ihago.money.api.fleettask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FleetMission extends AndroidMessage<FleetMission, Builder> {
    public static final ProtoAdapter<FleetMission> ADAPTER = null;
    public static final Parcelable.Creator<FleetMission> CREATOR = null;
    public static final String DEFAULT_MISSION_DESC = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fleettask.FleetMember#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FleetMember> finish_member;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String mission_desc;

    public static final class Builder extends Message.Builder<FleetMission, Builder> {
        public List<FleetMember> finish_member;
        public String mission_desc;

        public Builder() {
            this.finish_member = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FleetMission build() {
            return new FleetMission(this.mission_desc, this.finish_member, super.buildUnknownFields());
        }

        public Builder finish_member(List<FleetMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.finish_member = r1;
            return this;
        }

        public Builder mission_desc(String r1) {
            this.mission_desc = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FleetMission> r0 = ProtoAdapter.newMessageAdapter(FleetMission.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FleetMission(String r2, List<FleetMember> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FleetMission(String r2, List<FleetMember> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.mission_desc = r2;
        this.finish_member = Internal.immutableCopyOf("finish_member", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FleetMission) == true) goto L8;
        return false;
    L8:
        FleetMission r6 = (FleetMission) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.mission_desc, r6.mission_desc) == false) goto L15;
        if (this.finish_member.equals(r6.finish_member) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.mission_desc;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.finish_member.hashCode();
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
        r0.mission_desc = this.mission_desc;
        r0.finish_member = Internal.copyOf(this.finish_member);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
