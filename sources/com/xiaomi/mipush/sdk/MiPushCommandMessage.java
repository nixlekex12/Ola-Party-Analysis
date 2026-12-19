package com.xiaomi.mipush.sdk;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MiPushCommandMessage implements PushMessageHandler.a {
    private static final long serialVersionUID = 1;
    private String category;
    private String command;
    private List<String> commandArguments;
    private String reason;
    private long resultCode;

    public MiPushCommandMessage() {
    }

    public static MiPushCommandMessage fromBundle(Bundle r3) {
        MiPushCommandMessage r0 = new MiPushCommandMessage();
        r0.command = r3.getString("command");
        r0.resultCode = r3.getLong("resultCode");
        r0.reason = r3.getString("reason");
        r0.commandArguments = r3.getStringArrayList("commandArguments");
        r0.category = r3.getString("category");
        return r0;
    }

    public String getCategory() {
        return this.category;
    }

    public String getCommand() {
        return this.command;
    }

    public List<String> getCommandArguments() {
        return this.commandArguments;
    }

    public String getReason() {
        return this.reason;
    }

    public long getResultCode() {
        return this.resultCode;
    }

    public void setCategory(String r1) {
        this.category = r1;
    }

    public void setCommand(String r1) {
        this.command = r1;
    }

    public void setCommandArguments(List<String> r1) {
        this.commandArguments = r1;
    }

    public void setReason(String r1) {
        this.reason = r1;
    }

    public void setResultCode(long r1) {
        this.resultCode = r1;
    }

    public Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putString("command", this.command);
        r0.putLong("resultCode", this.resultCode);
        r0.putString("reason", this.reason);
        List<String> r1 = this.commandArguments;
        if (r1 == null) goto L5;
        r0.putStringArrayList("commandArguments", (ArrayList) r1);
    L5:
        r0.putString("category", this.category);
        return r0;
    }

    public String toString() {
        return "command={" + this.command + "}, resultCode={" + this.resultCode + "}, reason={" + this.reason + "}, category={" + this.category + "}, commandArguments={" + this.commandArguments + "}";
    }
}
