function getMemberList (params) {
  return $axios({
    url: '/user/page',
    method: 'get',
    params
  })
}

// 修改---启用禁用接口
function enableOrDisableEmployee1 (params) {
  return $axios({
    url: '/user/userstatus',
    method: 'put',
    data: { ...params }
  })
}
function enableOrDisableEmployee (params) {
  return $axios({
    url: '/user',
    method: 'put',
    data: { ...params }
  })
}
// 新增---添加用户
function addEmployee (params) {
  return $axios({
    url: '/user',
    method: 'post',
    data: { ...params }
  })
}

// 修改---添加用户
function editEmployee (params) {
  return $axios({
    url: '/user',
    method: 'put',
    data: { ...params }
  })
}

// 修改页面反查详情接口
function queryEmployeeById (id) {
  return $axios({
    url: `/user/${id}`,
    method: 'get'
  })}
  // 修改页面反查详情接口
  function queryuser () {
    return $axios({
      url: `/user/id`,
      method: 'get'
    })
}
// 删除接口
const deleteuse = (ids) => {
  return $axios({
    url: '/user',
    method: 'delete',
    params: { ids }
  })
}