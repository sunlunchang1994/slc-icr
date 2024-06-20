package android.slc.ruoyi.core.domain.vo;


import com.ruoyi.common.core.domain.entity.SysUser;

import java.io.Serializable;
import java.util.Set;

/**
 * @author slc
 * @date 2021-01-03 16:23
 */
public class LoginResult implements Serializable {
    private SysUser user;
    private Set<String> roles;
    private Set<String> permissions;
    private String  token;

    public SysUser getUser() {
        return user;
    }

    public void setUser(SysUser user) {
        this.user = user;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<String> permissions) {
        this.permissions = permissions;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
