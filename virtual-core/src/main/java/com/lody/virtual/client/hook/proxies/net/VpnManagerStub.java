package com.lody.virtual.client.hook.proxies.net;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.ReplaceCallingPkgMethodProxy;

import mirror.android.net.vpn.IVpnManager;

@RequiresApi(api = Build.VERSION_CODES.R)
public class VpnManagerStub extends BinderInvocationProxy {
    public VpnManagerStub() {
        super(IVpnManager.Stub.asInterface, Context.VPN_MANAGEMENT_SERVICE);
    }

    @Override
    protected void onBindMethods() {
        super.onBindMethods();
        addMethodProxy(new ReplaceCallingPkgMethodProxy("prepareVpn"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("setVpnPackageAuthorization"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("provisionVpnProfile"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("deleteVpnProfile"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("startVpnProfile"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("stopVpnProfile"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getProvisionedVpnProfileState"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isAlwaysOnVpnPackageSupported"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("setAlwaysOnVpnPackage"));
    }
}
