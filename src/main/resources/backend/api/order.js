// 查询列表页接口
const getOrderDetailPage = (params) => {
  return $axios({
    url: '/order/page',
    method: 'get',
    params
  })
}
// 查询列表页接口
const getUserOrderPage = (params) => {
  return $axios({
    url: '/order/userpage',
    method: 'get',
    params
  })
}
// 删除接口
const deleteorders = (id) => {
  return $axios({
    url: '/order',
    method: 'delete',
    params: { id }
  })
}
// 新增接口
const addOrder = (id) => {
  return $axios({
    url: '/order',
    method: 'put',
    params: { id }
  })
}

// 查看接口
const queryOrderDetailById = (id) => {
  return $axios({
    url: `/order/${id}`,
    method: 'get'
  })
}
